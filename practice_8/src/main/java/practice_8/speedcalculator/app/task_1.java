package practice_8.speedcalculator.app;

import practice_8.speedcalculator.exception.EmptyHistoryException;
import practice_8.speedcalculator.exception.InvalidTripException;
import practice_8.speedcalculator.model.TripResult;
import practice_8.speedcalculator.model.TripType;
import practice_8.speedcalculator.service.TripCsvStorage;
import practice_8.speedcalculator.service.TripHistory;

import java.io.IOException;
import java.nio.file.Path;

import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class task_1 {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            TripCsvStorage storage = new TripCsvStorage(Path.of("trips.csv"));
            TripHistory history = new TripHistory(storage);
            runMenu(scanner, history);
        } catch (NoSuchElementException endOfInput) {
            System.out.println("\nВвод завершён.");
        } catch (IOException error) {
            System.out.println("Не удалось прочитать trips.csv. " + error.getMessage());
        }
    }

    private static void runMenu(Scanner scanner, TripHistory history) {
        while (true) {
            System.out.println("\n--- ГЛАВНОЕ МЕНЮ ---");
            System.out.println("1. Рассчитать среднюю скорость");
            System.out.println("2. Показать историю по возрастанию скорости");
            System.out.println("3. Выход");
            System.out.print("Выберите пункт меню: ");

            switch (scanner.next()) {
                case "1" -> calculateTrip(scanner, history);
                case "2" -> printHistory(history);
                case "3" -> {
                    System.out.println("До свидания!");
                    return;
                }
                default -> System.out.println("Выберите пункт от 1 до 3.");
            }
        }
    }

    private static void calculateTrip(Scanner scanner, TripHistory history) {
        try {
            TripResult trip = inputData(scanner);
            history.add(trip);
            System.out.printf(Locale.ROOT, "Средняя скорость: %.4f км/ч%n", trip.calculateSpeed());
        } catch (InvalidTripException error) {
            System.out.println(error.getMessage());
        } catch (IOException error) {
            System.out.println("Не удалось сохранить поездку в trips.csv. " + error.getMessage());
        }
    }

    private static TripResult inputData(Scanner scanner) {
        TripType type = chooseTripType(scanner);
        double time = readNumber(scanner, "Введите общее время поездки (ч): ");

        double distance = switch (type) {
            case ONE_SECTION -> readDistance(scanner, "Введите расстояние (км): ");
            case TWO_SECTIONS -> {
                double first = readDistance(scanner, "Введите длину первого участка (км): ");
                double second = readDistance(scanner, "Введите длину второго участка (км): ");
                yield first + second;
            }
        };

        return new TripResult(type, time, distance);
    }

    private static TripType chooseTripType(Scanner scanner) {
        System.out.println("1. " + TripType.ONE_SECTION.getTitle());
        System.out.println("2. " + TripType.TWO_SECTIONS.getTitle());

        while (true) {
            System.out.print("Выберите тип поездки: ");
            String choice = scanner.next();
            try {
                return TripType.fromChoice(choice);
            } catch (IllegalArgumentException error) {
                System.out.println(error.getMessage());
            }
        }
    }

    private static double readNumber(Scanner scanner, String message) {
        System.out.print(message);

        while (true) {
            String input = scanner.next().replace(',', '.');
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException error) {
                System.out.print("Введите число: ");
            }
        }
    }

    private static double readDistance(Scanner scanner, String message) {
        double distance = readNumber(scanner, message);
        if (distance <= 0 || !Double.isFinite(distance)) {
            throw new InvalidTripException("Длина участка должна быть положительным конечным числом.");
        }
        return distance;
    }

    private static void printHistory(TripHistory history) {
        try {
            List<TripResult> trips = history.getSortedTrips();
            System.out.println("Поездки по возрастанию средней скорости:");
            for (TripResult trip : trips) {
                System.out.printf(Locale.ROOT, "%s — %.4f км за %.4f ч, средняя скорость %.4f км/ч%n",
                        trip.type().getTitle(), trip.distanceKm(), trip.timeHours(), trip.calculateSpeed());
            }
        } catch (EmptyHistoryException error) {
            System.out.println(error.getMessage());
        }
    }
}
