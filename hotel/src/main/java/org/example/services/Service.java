package org.example.services;

import org.example.entities.Booking;
import org.example.entities.Room;
import org.example.entities.RoomType;
import org.example.entities.User;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

public class Service {

    ArrayList<Room> rooms = new ArrayList<>();
    ArrayList<User> users = new ArrayList<>();
    ArrayList<Booking> bookings = new ArrayList<>();

    void setRoom(int roomNumber, RoomType roomType, int price) {
        //check if room already exist
        Room room = findRoom(roomNumber);

        if (room == null) {
            rooms.add(new Room(roomNumber, roomType, price));
        } else {
            room.updateRoom(roomType, price);
        }
    }

    void setUser(int userId, int balance) {
        if (findUser(userId) == null) {
            users.add(new User(userId, balance));
        }
    }

    void bookRoom(int userId, int roomNumber,
                  LocalDate checkIn, LocalDate checkOut) {

        if (!checkOut.isAfter(checkIn))
            throw new IllegalArgumentException("Invalid date range");

        User user = findUser(userId);
        Room room = findRoom(roomNumber);

        if (user == null || room == null)
            throw new IllegalArgumentException("User or room not found");

        // availability check
        for (Booking b : bookings) {
            if (b.getRoomNumber()==roomNumber && b.isReserved(checkIn, checkOut)) {
                throw new IllegalArgumentException("Room not available");
            }
        }

        int nights = (int)ChronoUnit.DAYS.between(checkIn, checkOut);
        int totalPrice =  nights * room.getPricePerNight();

        user.pay(totalPrice);
        bookings.add(new Booking(user, room, checkIn, checkOut, totalPrice));
    }

    void printAll() {
        System.out.println("Rooms : ");
        for (int i = rooms.size() - 1; i >= 0; i--)
            System.out.println(rooms.get(i));
        System.out.println("==========================");
        System.out.println("Bookings :");
        for (int i = bookings.size() - 1; i >= 0; i--)
            System.out.println(bookings.get(i));
    }

    void printAllUsers() {
        for (int i = users.size() - 1; i >= 0; i--)
            System.out.println(users.get(i));
    }

    private Room findRoom(int number) {
        return rooms.stream()
                .filter(r -> r.getRoomNumber() == number)
                .findFirst().orElse(null);
    }

    private User findUser(int id) {
        return users.stream()
                .filter(u -> u.getId() == id)
                .findFirst().orElse(null);
    }
}
