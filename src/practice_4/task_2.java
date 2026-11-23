package practice_4;

import java.time.LocalDate;
import java.util.Objects;

public class task_2 {
    public static void main(String[] args) {
        LocalDate date = LocalDate.of(2026, 11, 22);

        Payment cash = new CashPayment(1000, date, "Заказ", 1200);
        Payment card = new CardPayment(1000, date, "Заказ", "1234");
        Payment transfer = new BankTransferPayment(1000, date, "Заказ", "T-101");
        Payment[] payments = {cash, card, transfer};

        for (Payment payment : payments) {
            System.out.println(payment);
            System.out.println("Комиссия: " + payment.calculateCommission());
        }
    }
}

abstract class Payment {
    private double amount;
    private LocalDate date;
    private String purpose;

    public Payment(double amount, LocalDate date, String purpose) {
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

        Payment payment = (Payment) other;
        boolean sameAmount = Double.compare(amount, payment.amount) == 0;
        boolean sameDate = Objects.equals(date, payment.date);
        boolean samePurpose = Objects.equals(purpose, payment.purpose);
        return sameAmount && sameDate && samePurpose;
    }

    @Override
    public int hashCode() {
        return Objects.hash(amount, date, purpose);
    }
}

class CashPayment extends Payment {
    private double receivedAmount;

    public CashPayment(double amount, LocalDate date, String purpose, double receivedAmount) {
        super(amount, date, purpose);
        this.receivedAmount = receivedAmount;
    }

    @Override
    public double calculateCommission() {
        return 0;
    }

    @Override
    public String getDescription() {
        double change = receivedAmount - getAmount();
        return "Оплата наличными (получено: " + receivedAmount + ", сдача: " + change + ")";
    }
}

class CardPayment extends Payment {
    private String lastFourDigits;

    public CardPayment(double amount, LocalDate date, String purpose, String lastFourDigits) {
        super(amount, date, purpose);
        this.lastFourDigits = lastFourDigits;
    }

    @Override
    public double calculateCommission() {
        return getAmount() * 0.02; // 2% of the amount
    }

    @Override
    public String getDescription() {
        return "Оплата картой (последние цифры: " + lastFourDigits + ")";
    }

    @Override
    public boolean equals(Object other) {
        if (!super.equals(other)) {
            return false;
        }

        CardPayment payment = (CardPayment) other;
        return Objects.equals(lastFourDigits, payment.lastFourDigits);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), lastFourDigits);
    }
}

class BankTransferPayment extends Payment {
    private String transferNumber;

    public BankTransferPayment(double amount, LocalDate date, String purpose, String transferNumber) {
        super(amount, date, purpose);
        this.transferNumber = transferNumber;
    }

    @Override
    public double calculateCommission() {
        return getAmount() * 0.01; // 1% of the amount
    }

    @Override
    public String getDescription() {
        return "Банковский перевод (номер: " + transferNumber + ")";
    }

    @Override
    public boolean equals(Object other) {
        if (!super.equals(other)) {
            return false;
        }

        BankTransferPayment payment = (BankTransferPayment) other;
        return Objects.equals(transferNumber, payment.transferNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), transferNumber);
    }
}
