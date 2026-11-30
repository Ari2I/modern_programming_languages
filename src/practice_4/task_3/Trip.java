package practice_4.task_3;

public abstract class Trip implements Comparable<Trip> {
    private final double timeHours;

    public Trip(double timeHours) {
        checkValue(timeHours, "Время поездки");
        this.timeHours = timeHours;
    }

    public double getTimeHours() {
        return timeHours;
    }

    public abstract double calculateSpeed();

    @Override
    public int compareTo(Trip other) {
        return Double.compare(calculateSpeed(), other.calculateSpeed());
    }

    static boolean isPositiveFinite(double value) {
        return Double.isFinite(value) && value > 0;
    }

    protected static void checkValue(double value, String parameter) {
        if (!isPositiveFinite(value)) {
            throw new IllegalArgumentException(parameter + " должно быть положительным конечным числом.");
        }
    }

    @Override
    public boolean equals(Object other) {
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        Trip trip = (Trip) other;
        return Double.compare(timeHours, trip.timeHours) == 0;
    }

    @Override
    public int hashCode() {
        return Double.hashCode(timeHours);
    }
}
