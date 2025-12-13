package org.example;

import org.example.exception.InsufficientFundsException;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Account implements AccountService {
    private final List<Transaction> transactions = new ArrayList<>();
    private int balance = 0;
    private final Lock lock = new ReentrantLock();
    private static final DateTimeFormatter OUTPUT_DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    @Override
    public void deposit(int amount) {
        deposit(amount, LocalDateTime.now());
    }

    @Override
    public void withdraw(int amount) {
        withdraw(amount, LocalDateTime.now());
    }

    @Override
    public void printStatement() {
        List<Transaction> snapshot;
        lock.lock();
        try {
            snapshot = new ArrayList<>(transactions);
        } finally {
            lock.unlock();
        }
        snapshot.sort(Comparator.comparing(Transaction::getDate));
        System.out.println("Date \t|| Amount || Balance");
        // print reverse (most recent first)
        for (int i = snapshot.size() - 1; i >= 0; i--) {
            Transaction t = snapshot.get(i);
            String date = t.getDate().format(OUTPUT_DATE_FORMAT);
            String amt = String.valueOf(t.getAmount());
            String bal = String.valueOf(t.getBalanceAfter());
            System.out.printf("%s || %s || %s%n", date, amt, bal);
        }
    }

    /**
     * Deposit with explicit date only for acceptance test.
     */
    public void deposit(int amount, LocalDateTime date) {
        if (date == null) throw new IllegalArgumentException("date must not be null");
        if (amount <= 0) throw new IllegalArgumentException("amount must be positive");
        recordTransaction(+amount, date);
    }

    /**
     * Withdraw with explicit date only for acceptance test.
     */
    public void withdraw(int amount, LocalDateTime date) {
        if (date == null) throw new IllegalArgumentException("date must not be null");
        if (amount <= 0) throw new IllegalArgumentException("amount must be positive");
        // withdrawal stored as negative amount
        recordTransaction(-amount, date);
    }

    private void recordTransaction(int signedAmount, LocalDateTime date) {
        lock.lock();
        try {
            // If it's a withdrawal (signedAmount < 0)
            if (signedAmount < 0) {
                int withdrawAmount = -signedAmount;
                if (withdrawAmount > balance) {
                    throw new InsufficientFundsException(
                            String.format("Cannot withdraw %d: current balance is %d", withdrawAmount, balance)
                    );
                }
            }
            balance += signedAmount;
            Transaction transaction = new Transaction(date, signedAmount, balance);
            transactions.add(transaction);
        } finally {
            lock.unlock();
        }
    }

    /**
     * helper methode for tests
     * @return account balance
     */
    public int getBalance() {
        lock.lock();
        try {
            return balance;
        } finally {
            lock.unlock();
        }
    }
}
