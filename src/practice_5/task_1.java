package practice_5;

import practice_4.task_3.DirectTrip;
import practice_4.task_3.Trip;
import practice_4.task_3.TwoDistTrip;

import java.util.Arrays;
import java.util.Locale;

public class task_1 {
    public static void main(String[] args) {
        Trip firstTrip = new DirectTrip(2, 120);
        Trip secondTrip = new TwoDistTrip(3, 60, 90);
        Trip thirdTrip = new DirectTrip(2, 110);
        Trip[] trips = {firstTrip, secondTrip, thirdTrip};

        System.out.println("Поездки до сортировки:");
        printTrips(trips);

        Arrays.sort(trips);

        System.out.println("\nПоездки по возрастанию средней скорости:");
        printTrips(trips);
    }

    private static void printTrips(Trip[] trips) {
        for (Trip trip : trips) {
            System.out.println(trip);
            System.out.printf(Locale.ROOT, "Средняя скорость: %.4f км/ч%n", trip.calculateSpeed());
        }
    }
}
