package practice_7.speedcalculator.service;

import practice_7.speedcalculator.exception.EmptyHistoryException;
import practice_7.speedcalculator.model.TripResult;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TripHistory {
    private final List<TripResult> trips = new ArrayList<>();

    public void add(TripResult trip) {
        trips.add(trip);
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
