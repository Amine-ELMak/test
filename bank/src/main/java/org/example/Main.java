package org.example;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Account acc = new Account();

        // acceptance test scenario
        acc.deposit(1000, LocalDate.of(2012, 1,10).atStartOfDay());
        acc.deposit(2000, LocalDate.of(2012, 1,13).atStartOfDay());
        acc.withdraw(500, LocalDate.of(2012, 1,14).atStartOfDay());

        acc.printStatement();
    }
}