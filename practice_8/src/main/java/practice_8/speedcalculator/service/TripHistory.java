package practice_8.speedcalculator.service;

import practice_8.speedcalculator.exception.EmptyHistoryException;
import practice_8.speedcalculator.model.TripResult;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TripHistory {
    private final TripCsvStorage storage;
    private List<TripResult> trips;

    public TripHistory(TripCsvStorage storage) throws IOException {
        this.storage = storage;
        trips = storage.load();
    }

    public void add(TripResult trip) throws IOException {
        List<TripResult> updatedTrips = new ArrayList<>(trips);
        updatedTrips.add(trip);
        storage.save(updatedTrips);
        trips = updatedTrips;
    }

    public List<TripResult> getSortedTrips() throws EmptyHistoryException {
        if (trips.isEmpty()) {
            throw new EmptyHistoryException("История пока пуста. Сначала рассчитайте скорость поездки.");
        }

        List<TripResult> sortedTrips = new ArrayList<>(trips);
        Collections.sort(sortedTrips);
        return sortedTrips;
    }
}
