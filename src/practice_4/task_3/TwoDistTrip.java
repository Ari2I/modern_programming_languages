package practice_4.task_3;

import java.util.Objects;

public final class TwoDistTrip extends Trip {
    private final double firstDistanceKm;
    private final double secondDistanceKm;

    public TwoDistTrip(double timeHours, double firstDistanceKm, double secondDistanceKm) {
        super(timeHours);
        checkValue(firstDistanceKm, "Расстояние первого участка");
        checkValue(secondDistanceKm, "Расстояние второго участка");
        this.firstDistanceKm = firstDistanceKm;
        this.secondDistanceKm = secondDistanceKm;
        checkValue(calculateSpeed(), "Значение средней скорости");
    }

    @Override
    public double calculateSpeed() {
        return (firstDistanceKm + secondDistanceKm) / getTimeHours();
    }

    @Override
    public String toString() {
        return "Поездка с двумя участками: время " + getTimeHours()
                + " ч, первый участок " + firstDistanceKm + " км, второй участок " + secondDistanceKm + " км";
    }

    @Override
    public boolean equals(Object other) {
        if (!super.equals(other)) {
            return false;
        }
        TwoDistTrip trip = (TwoDistTrip) other;
        return Double.compare(firstDistanceKm, trip.firstDistanceKm) == 0
                && Double.compare(secondDistanceKm, trip.secondDistanceKm) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), firstDistanceKm, secondDistanceKm);
    }
}
