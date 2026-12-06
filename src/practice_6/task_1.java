package practice_6;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class task_1 {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            runMenu(scanner);
        } catch (NoSuchElementException endOfInput) {
            System.out.println("\nВвод завершён.");
        }
    }

    private static void runMenu(Scanner scanner) {
        ArrayList<TripResult> history = new ArrayList<>();

        while (true) {
            System.out.println("\n--- ГЛАВНОЕ МЕНЮ ---");
            System.out.println("1. Рассчитать среднюю скорость");
            System.out.println("2. Показать историю по возрастанию скорости");
            System.out.println("3. Выход");
            System.out.print("Выберите пункт меню: ");

            switch (scanner.next()) {
                case "1":
                    try {
                        TripResult trip = inputData(scanner);
                        history.add(trip);
                        System.out.printf(Locale.ROOT, "Средняя скорость: %.4f км/ч%n",
                                trip.calculateSpeed());
                    } catch (IllegalArgumentException error) {
                        System.out.println(error.getMessage());
                    }
                    break;
                case "2":
                    printHistory(history);
                    break;
                case "3":
                    System.out.println("До свидания!");
                    return;
                default:
                    System.out.println("Выберите пункт от 1 до 3.");
            }
        }
    }

    private static TripResult inputData(Scanner scanner) {
        TripType type = chooseTripType(scanner);
        double time = readNumber(scanner, "Введите общее время поездки (ч): ");

        double distance = switch (type) {
            case ONE_SECTION -> readNumber(scanner, "Введите расстояние (км): ");
            case TWO_SECTIONS -> {
                double first = readNumber(scanner, "Введите длину первого участка (км): ");
                double second = readNumber(scanner, "Введите длину второго участка (км): ");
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

            if (choice.equals("1")) {
                return TripType.ONE_SECTION;
            }
            if (choice.equals("2")) {
                return TripType.TWO_SECTIONS;
            }

            System.out.println("Выберите 1 или 2.");
        }
    }

    private static double readNumber(Scanner scanner, String message) {
        System.out.print(message);

        while (true) {
            String input = scanner.next().replace(',', '.');
            try {
                double value = Double.parseDouble(input);
                if (TripResult.isPositiveFinite(value)) {
                    return value;
                }
            } catch (NumberFormatException error) {
                // Ниже просим повторить ввод.
            }

            System.out.print("Положительное число (без бесконечности). Повторите ввод: ");
        }
    }

    private static void printHistory(ArrayList<TripResult> history) {
        if (history.isEmpty()) {
            System.out.println("История пока пуста.");
            return;
        }

        Collections.sort(history);
        System.out.println("Поездки по возрастанию средней скорости:");
        for (TripResult trip : history) {
            System.out.printf(Locale.ROOT, "%s — %.4f км за %.4f ч, средняя скорость %.4f км/ч%n",
                    trip.type().getTitle(), trip.distanceKm(), trip.timeHours(), trip.calculateSpeed());
        }
    }
}
