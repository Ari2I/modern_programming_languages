package practice_4.task_3;

import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class task_3 {
    public static void main(String[] args) {
        demonstrateTrips();

        Scanner scanner = new Scanner(System.in);
        boolean isRunning = true;

        while (isRunning) {
            System.out.println("\n--- ГЛАВНОЕ МЕНЮ ---");
            System.out.println("1. Выполнить расчёт скорости");
            System.out.println("2. Выход");
            System.out.print("Выберите пункт меню: ");

            if (!scanner.hasNext()) {
                break;
            }

            String choice = scanner.next();
            switch (choice) {
                case "1":
                    try {
                        Trip trip = inputData(scanner);
                        outputData(trip.calculateSpeed());
                    } catch (IllegalArgumentException error) {
                        System.out.println(error.getMessage());
                    } catch (NoSuchElementException endOfInput) {
                        isRunning = false;
                    }
                    break;
                case "2":
                    System.out.println("\nВыход из программы. До свидания!");
                    isRunning = false;
                    break;
                default:
                    System.out.println("\nОшибка: Неверный пункт меню! Выберите от 1 до 2.");
                    break;
            }
        }
        scanner.close();
    }

    private static Trip inputData(Scanner scanner) {
        System.out.print("Введите время (ч): ");
        double time = checkData(scanner);

        System.out.print("Введите расстояние (км): ");
        double distance = checkData(scanner);
        return new DirectTrip(time, distance);
    }

    private static double checkData(Scanner scanner) {
        while (true) {
            if (!scanner.hasNextDouble()) {
                scanner.next();
                System.out.print("Ошибка! Введите число: ");
                continue;
            }

            double value = scanner.nextDouble();
            if (Trip.isPositiveFinite(value)) {
                return value;
            }
            System.out.print("Число должно быть положительным и конечным! Повторите ввод: ");
        }
    }

    private static void outputData(double speed) {
        System.out.printf(Locale.ROOT, "Средняя скорость: %.4f км/ч%n", speed);
    }

    private static void demonstrateTrips() {
        Trip trip = new DirectTrip(2, 120);
        Trip secondTrip = new TwoDistTrip(3, 60, 90);
        Trip[] trips = {trip, secondTrip};

        System.out.println("Поездки в массиве Trip[]:");
        for (Trip currentTrip : trips) {
            System.out.println(currentTrip);
            outputData(currentTrip.calculateSpeed());
        }

        Trip sameTrip = new DirectTrip(2, 120);
        Trip differentTrip = new DirectTrip(2, 100);
        System.out.println();
        System.out.println("equals() для одинаковых поездок: " + trip.equals(sameTrip));
        System.out.println("equals() для разных поездок: " + trip.equals(differentTrip));
        System.out.println("hashCode() первой поездки: " + trip.hashCode());
        System.out.println("hashCode() одинаковой поездки: " + sameTrip.hashCode());
    }
}
