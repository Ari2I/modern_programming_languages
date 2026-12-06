package practice_8.speedcalculator.service;

import practice_8.speedcalculator.exception.InvalidTripException;
import practice_8.speedcalculator.model.TripResult;
import practice_8.speedcalculator.model.TripType;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVPrinter;
import org.apache.commons.csv.CSVRecord;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;

public class TripCsvStorage {
    private static final String[] HEADERS = {"type", "timeHours", "distanceKm"};
    private final Path file;

    public TripCsvStorage(Path file) {
        this.file = file.toAbsolutePath();
    }

    public List<TripResult> load() throws IOException {
        List<TripResult> trips = new ArrayList<>();
        if (Files.notExists(file)) {
            return trips;
        }

        CSVFormat format = CSVFormat.DEFAULT.builder()
                .setHeader()
                .setSkipHeaderRecord(true)
                .get();

        try (CSVParser parser = CSVParser.parse(file, StandardCharsets.UTF_8, format)) {
            if (!parser.getHeaderNames().equals(List.of(HEADERS))) {
                throw new IOException("Ожидались столбцы type, timeHours, distanceKm.");
            }

            for (CSVRecord row : parser.getRecords()) {
                trips.add(readTrip(row));
            }
        } catch (IllegalArgumentException error) {
            throw new IOException("Некорректный заголовок CSV.", error);
        } catch (UncheckedIOException error) {
            throw error.getCause();
        }
        return trips;
    }

    private TripResult readTrip(CSVRecord row) throws IOException {
        try {
            if (row.size() != HEADERS.length) {
                throw new IllegalArgumentException("Неверное количество столбцов.");
            }

            TripType type = TripType.valueOf(row.get("type"));
            double time = Double.parseDouble(row.get("timeHours"));
            double distance = Double.parseDouble(row.get("distanceKm"));
            return new TripResult(type, time, distance);
        } catch (IllegalArgumentException | InvalidTripException error) {
            throw new IOException("Неверные данные в записи №" + row.getRecordNumber() + ".", error);
        }
    }

    public void save(List<TripResult> trips) throws IOException {
        CSVFormat format = CSVFormat.DEFAULT.builder().setHeader(HEADERS).get();
        Path tempFile = Files.createTempFile(file.getParent(), "trips-", ".tmp");

        try {
            try (BufferedWriter writer = Files.newBufferedWriter(tempFile, StandardCharsets.UTF_8);
                 CSVPrinter printer = new CSVPrinter(writer, format)) {
                for (TripResult trip : trips) {
                    printer.printRecord(trip.type().name(), trip.timeHours(), trip.distanceKm());
                }
            }

            // Меняем файл истории после того, как все строки записаны.
            try {
                Files.move(tempFile, file, StandardCopyOption.REPLACE_EXISTING,
                        StandardCopyOption.ATOMIC_MOVE);
            } catch (AtomicMoveNotSupportedException error) {
                Files.move(tempFile, file, StandardCopyOption.REPLACE_EXISTING);
            }
        } finally {
            Files.deleteIfExists(tempFile);
        }
    }
}
