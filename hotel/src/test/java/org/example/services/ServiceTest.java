package org.example.services;

import org.example.entities.RoomType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class ServiceTest {

    Service service;

    @BeforeEach
    void setup() {
        service = new Service();

        service.setRoom(1, RoomType.STANDARD, 1000);
        service.setRoom(2, RoomType.JUNIOR, 2000);

        service.setUser(1, 5000);
        service.setUser(2, 10000);
    }

    @Test
    void bookingWithInvalidDatesShouldFail() {
        assertThrows(IllegalArgumentException.class, () ->
                service.bookRoom(
                        1, 1,
                        LocalDate.of(2025, 12, 13),
                        LocalDate.of(2025, 12, 10)
                )
        );
    }

    @Test
    void bookingWithInsufficientBalanceShouldFail() {
        assertThrows(IllegalArgumentException.class, () ->
                service.bookRoom(
                        1, 2,
                        LocalDate.of(2025, 12, 13),
                        LocalDate.of(2025, 12, 20)
                )
        );
    }

    @Test
    void bookingWhenRoomNotAvailableShouldFail() {
        service.bookRoom(
                1, 1,
                LocalDate.of(2025, 12, 13),
                LocalDate.of(2025, 12, 15)
        );

        assertThrows(IllegalArgumentException.class, () ->
                service.bookRoom(
                        2, 1,
                        LocalDate.of(2025, 12, 10),
                        LocalDate.of(2025, 12, 16)
                )
        );
    }



}