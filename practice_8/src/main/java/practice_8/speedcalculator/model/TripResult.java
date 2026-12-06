package practice_8.speedcalculator.model;

import practice_8.speedcalculator.exception.InvalidTripException;

public record TripResult(TripType type, double timeHours, double distanceKm)
        implements Comparable<TripResult> {

    public TripResult {
        if (type == null) {
            throw new InvalidTripException("Выберите тип поездки.");
        }
        if (!isPositiveFinite(timeHours)) {
            throw new InvalidTripException("Время поездки должно быть положительным конечным числом.");
        }
        if (!isPositiveFinite(distanceKm) || !isPositiveFinite(distanceKm / timeHours)) {
            throw new InvalidTripException("Слишком большие или маленькие значения для расчёта.");
        }
    }

    public double calculateSpeed() {
        return distanceKm / timeHours;
    }

    @Override
    public int compareTo(TripResult other) {
        return Double.compare(calculateSpeed(), other.calculateSpeed());
    }

    private static boolean isPositiveFinite(double value) {
        return value > 0 && Double.isFinite(value);
    }
}
