package practice_4.task_3;

import java.util.Objects;

public final class DirectTrip extends Trip {
    private final double distanceKm;

    public DirectTrip(double timeHours, double distanceKm) {
        super(timeHours);
        checkValue(distanceKm, "Расстояние");
        this.distanceKm = distanceKm;
        checkValue(calculateSpeed(), "Значение средней скорости");
    }

    @Override
    public double calculateSpeed() {
        return distanceKm / getTimeHours();
    }

    @Override
    public String toString() {
        return "Поездка с одним участком: время " + getTimeHours()
                + " ч, расстояние " + distanceKm + " км";
    }

    @Override
    public boolean equals(Object other) {
        if (!super.equals(other)) {
            return false;
        }
        DirectTrip trip = (DirectTrip) other;
        return Double.compare(distanceKm, trip.distanceKm) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), distanceKm);
    }
}
