package practice_4;

import java.time.LocalDate;

// Используем классы платежей из task_2.java.
// Чтобы найти общую комиссию, складываем комиссии всех платежей.
public class task_4 {
    public static void main(String[] args) {
        LocalDate date = LocalDate.of(2026, 11, 22);

        Payment[] payments = {
                new CashPayment(1000, date, "Заказ 1", 1200),
                new CashPayment(800, date, "Заказ 2", 800),
                new CardPayment(1000, date, "Заказ 3", "1234"),
                new CardPayment(1500, date, "Заказ 4", "4321"),
                new BankTransferPayment(2000, date, "Заказ 5", "T-101"),
                new BankTransferPayment(3000, date, "Заказ 6", "T-102")
        };

        double totalCommission = 0;

        for (Payment payment : payments) {
            double commission = payment.calculateCommission();
            totalCommission += commission;

            System.out.println(payment.toString());
            System.out.println("Комиссия: " + commission);
        }

        System.out.println("Общая комиссия: " + totalCommission);
    }
}
