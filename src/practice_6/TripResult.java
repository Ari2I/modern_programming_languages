package practice_6;

public record TripResult(TripType type, double timeHours, double distanceKm)
        implements Comparable<TripResult> {

    public TripResult {
        if (type == null) {
            throw new IllegalArgumentException("Выберите тип поездки.");
        }
        if (!isPositiveFinite(timeHours) || !isPositiveFinite(distanceKm)
                || !isPositiveFinite(distanceKm / timeHours)) {
            throw new IllegalArgumentException("Слишком большие или маленькие значения для расчёта.");
        }
    }

    public double calculateSpeed() {
        return distanceKm / timeHours;
    }

    @Override
    public int compareTo(TripResult other) {
        return Double.compare(calculateSpeed(), other.calculateSpeed());
    }

    static boolean isPositiveFinite(double value) {
        return value > 0 && Double.isFinite(value);
    }
}
