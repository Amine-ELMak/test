package org.example.services;

import org.example.entities.RoomType;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class AcceptanceTest {

    @Test
    void acceptanceTest(){
        Service service =  new Service();

        service.setRoom(1, RoomType.STANDARD, 1000);
        service.setRoom(2, RoomType.JUNIOR, 2000);
        service.setRoom(3, RoomType.SUITE, 3000);

        service.setUser(1, 5000);
        service.setUser(2, 10000);

        //this test case fail because of insufficient balance
        assertThrows(IllegalArgumentException.class, () ->service.bookRoom(1, 2,
                LocalDate.of(2026, 6, 30),
                LocalDate.of(2026, 7, 7)));

        //this test case fail because checking date is after checkout
        assertThrows(IllegalArgumentException.class, () -> service.bookRoom(1, 2,
                LocalDate.of(2026, 7, 7),
                LocalDate.of(2026, 6, 30)));

        service.bookRoom(1, 1,
                LocalDate.of(2026, 7, 7),
                LocalDate.of(2026, 7, 8));

        //this test case fail because room with "id=1" is already reserved
        assertThrows(IllegalArgumentException.class, () -> service.bookRoom(2, 1,
                LocalDate.of(2026, 7, 7),
                LocalDate.of(2026, 7, 9)));

        service.bookRoom(2, 3,
                LocalDate.of(2026, 7, 7),
                LocalDate.of(2026, 7, 8));

        service.setRoom(1, RoomType.SUITE, 10000);

        assertEquals(3, service.rooms.size());
        assertEquals(2, service.users.size());

        System.out.println("Print All : ");
        service.printAll();
        System.out.println("\nPrint All Users : ");
        service.printAllUsers();

    }
}