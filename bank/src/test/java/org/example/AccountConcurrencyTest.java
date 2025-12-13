package org.example;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static org.junit.jupiter.api.Assertions.*;

class AccountConcurrencyTest {

    @Test
    void concurrentDepositsAndWithdrawsShouldBeConsistent() throws InterruptedException {
        Account acc = new Account();

        int threadCount = 50;
        int opsPerThread = 1000;

        ExecutorService pool = Executors.newFixedThreadPool(threadCount);
        CountDownLatch latch = new CountDownLatch(threadCount);

        Runnable task = () -> {
            for (int i = 0; i < opsPerThread; i++) {
                acc.deposit(1, LocalDateTime.now());
                acc.withdraw(1, LocalDateTime.now());
                acc.deposit(2, LocalDateTime.now());
            }
            latch.countDown();
        };

        for (int i = 0; i < threadCount; i++) {
            pool.submit(task);
        }

        latch.await();
        pool.shutdown();

        int expected = threadCount * opsPerThread * 2;

        assertEquals(expected, acc.getBalance());
    }

}