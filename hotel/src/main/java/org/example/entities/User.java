package org.example.entities;

public class User {
    private final int id;
    private int balance;

    public User(int id, int balance) {
        if (balance < 0) throw new IllegalArgumentException("Negative balance");
        this.id = id;
        this.balance = balance;
    }

    public int getId() {
        return id;
    }

    public void pay(int amount) {
        if (amount > balance)
            throw new IllegalArgumentException("Insufficient balance");
        balance -= amount;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", balance=" + balance +
                '}';
    }
}
