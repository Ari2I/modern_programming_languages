package practice_4;

import java.time.LocalDate;

// Покупку можно оплатить наличными или картой.
// У каждого платежа есть сумма, дата и назначение.
public class task_3 {
    public static void main(String[] args) {
        LocalDate date = LocalDate.of(2026, 11, 22);

        CheckedPayment cash = new CheckedCashPayment(1000, date, "Заказ", 1200);
        CheckedPayment card = new CheckedCardPayment(1000, date, "Заказ", "1234");
        CheckedPayment[] payments = {cash, card};

        for (CheckedPayment payment : payments) {
            System.out.println(payment.toString());
            System.out.println("Комиссия: " + payment.calculateCommission());
        }

        CheckedPayment sameCard = new CheckedCardPayment(1000, date, "Заказ", "1234");
        CheckedPayment differentCard = new CheckedCardPayment(1000, date, "Заказ", "4321");
        System.out.println("Платежи с одинаковыми данными равны: " + (card.equals(sameCard) ? "да" : "нет"));
        System.out.println("Хеш-коды совпадают: " + (card.hashCode() == sameCard.hashCode() ? "да" : "нет"));
        System.out.println("Платежи с разными цифрами карты равны: " + (card.equals(differentCard) ? "да" : "нет"));
    }
}

abstract class CheckedPayment {
    private double amount;
    private LocalDate date;
    private String purpose;

    public CheckedPayment(double amount, LocalDate date, String purpose) {
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Сумма должна быть положительным конечным числом.");
        }
        if (date == null) {
            throw new IllegalArgumentException("Укажите дату платежа.");
        }
        if (purpose == null || purpose.trim().isEmpty()) {
            throw new IllegalArgumentException("Укажите назначение платежа.");
        }

        this.amount = amount;
        this.date = date;
        this.purpose = purpose;
    }

    public double getAmount() {
        return amount;
    }

    public abstract double calculateCommission();

    public abstract String getDescription();

    @Override
    public String toString() {
        return getDescription() + ", сумма: " + amount
                + ", дата: " + date + ", назначение: " + purpose;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }

        CheckedPayment payment = (CheckedPayment) other;
        return amount == payment.amount
                && date.equals(payment.date)
                && purpose.equals(payment.purpose);
    }

    @Override
    public int hashCode() {
        return Double.hashCode(amount) + date.hashCode() + purpose.hashCode();
    }
}

class CheckedCashPayment extends CheckedPayment {
    private double receivedAmount;

    public CheckedCashPayment(double amount, LocalDate date, String purpose, double receivedAmount) {
        super(amount, date, purpose);
        if (!Double.isFinite(receivedAmount) || receivedAmount < amount) {
            throw new IllegalArgumentException("Переданных наличных должно хватать на оплату.");
        }
        this.receivedAmount = receivedAmount;
    }

    @Override
    public double calculateCommission() {
        return 0;
    }

    @Override
    public String getDescription() {
        double change = receivedAmount - getAmount();
        return "Оплата наличными, сдача: " + change;
    }
}

class CheckedCardPayment extends CheckedPayment {
    private String lastFourDigits;

    public CheckedCardPayment(double amount, LocalDate date, String purpose, String lastFourDigits) {
        super(amount, date, purpose);
        if (lastFourDigits == null || lastFourDigits.length() != 4) {
            throw new IllegalArgumentException("Введите ровно четыре цифры карты.");
        }
        for (int i = 0; i < 4; i++) {
            char digit = lastFourDigits.charAt(i);
            if (digit < '0' || digit > '9') {
                throw new IllegalArgumentException("Введите ровно четыре цифры карты.");
            }
        }
        this.lastFourDigits = lastFourDigits;
    }

    @Override
    public double calculateCommission() {
        return getAmount() * 0.02;
    }

    @Override
    public String getDescription() {
        return "Оплата картой, последние цифры: " + lastFourDigits;
    }

    @Override
    public boolean equals(Object other) {
        if (!super.equals(other)) {
            return false;
        }

        CheckedCardPayment payment = (CheckedCardPayment) other;
        return lastFourDigits.equals(payment.lastFourDigits);
    }

    @Override
    public int hashCode() {
        return super.hashCode() + lastFourDigits.hashCode();
    }
}
