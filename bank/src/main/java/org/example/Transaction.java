package org.example;


import java.time.LocalDateTime;
import java.util.Objects;

public class Transaction {
    private final LocalDateTime date;
    private final int amount;
    private final int balanceAfter;

    public Transaction(LocalDateTime date, int amount, int balanceAfter) {
        this.date = Objects.requireNonNull(date, "date must not be null");
        this.amount = amount;
        this.balanceAfter = balanceAfter;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public int getAmount() {
        return amount;
    }

    public int getBalanceAfter() {
        return balanceAfter;
    }

}
