package org.example;

import org.example.exception.InsufficientFundsException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AccountTest {

    @Test
    void depositIncreasesBalance() {
        Account acc = new Account();
        acc.deposit(1000);

        assertEquals(1000, acc.getBalance());
    }

    @Test
    void withdrawalDecreasesBalance() {
        Account acc = new Account();
        acc.deposit(1000);
        acc.withdraw(300);

        assertEquals(700, acc.getBalance());
    }

    @Test
    void cannotDepositZeroOrNegative() {
        Account acc = new Account();
        assertThrows(IllegalArgumentException.class, () -> acc.deposit(0));
        assertThrows(IllegalArgumentException.class, () -> acc.deposit(-10));
    }

    @Test
    void cannotWithdrawMoreThanBalance() {
        Account acc = new Account();
        acc.deposit(1000);

        assertThrows(InsufficientFundsException.class, () ->
                acc.withdraw(2000));
    }

    @Test
    void transactionsHaveCorrectBalanceAfter() {
        Account acc = new Account();

        acc.deposit(1000);
        acc.deposit(500);
        acc.withdraw(200);

        assertEquals(1300, acc.getBalance());
    }
}