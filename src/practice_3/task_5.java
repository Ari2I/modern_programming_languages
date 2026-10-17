package practice_3;

import java.util.Scanner;

public class task_5 {

    public static double checkData(Scanner scanner) {
        while (true) {
            if (!scanner.hasNextDouble()) {
                System.out.print("Ошибка! Введите число: ");
                scanner.next();
                continue;
            }

            double value = scanner.nextDouble();

            if (value > 0 && Double.isFinite(value)) {
                return value;
            }

            System.out.print("Число должно быть больше нуля! Повторите ввод: ");
        }
    }
    public static void inputData(Scanner scanner, double[] data) {
        System.out.print("Введите время: ");
        data[0] = checkData(scanner);

        System.out.print("Введите расстояние: ");
        data[1] = checkData(scanner);
    }

    public static void calculateSpeed(double[] data) {

        data[2] = data[1] / data[0];
    }

    public static void outputData(double[] data) {
        System.out.println("Скорость: " + data[2]);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean isRunning = true;

        while (isRunning) {
            System.out.println("\n--- ГЛАВНОЕ МЕНЮ ---");
            System.out.println("1. Выполнить расчёт скорости");
            System.out.println("2. Выход");
            System.out.print("Выберите пункт меню: ");

            String choice = scanner.next();
            double[] data = new double[3];

            switch (choice) {
                case "1":
                    inputData(scanner, data);
                    calculateSpeed(data);
                    outputData(data);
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
}