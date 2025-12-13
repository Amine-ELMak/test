package org.example.entities;

import java.time.LocalDate;

public class Booking {
    private final int userId;
    private final int roomNumber;
    private final RoomType roomTypeAtBooking;
    private final int pricePerNightAtBooking;
    private final LocalDate checkIn;
    private final LocalDate checkOut;

    private final int totalPrice;

    public Booking(User user, Room room,
                   LocalDate checkIn, LocalDate checkOut,
                   int totalPrice) {

        this.userId = user.getId();
        this.roomNumber = room.getRoomNumber();
        this.roomTypeAtBooking = room.getType();
        this.pricePerNightAtBooking = room.getPricePerNight();
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.totalPrice = totalPrice;
    }

    public boolean isReserved(LocalDate in, LocalDate out) {
        return !(out.isEqual(checkIn) || out.isBefore(checkIn)
                || in.isEqual(checkOut) || in.isAfter(checkOut));
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    @Override
    public String toString() {
        return "Booking{" +
                "userId=" + userId +
                ", roomNumber=" + roomNumber +
                ", roomTypeAtBooking=" + roomTypeAtBooking +
                ", pricePerNightAtBooking=" + pricePerNightAtBooking +
                ", checkIn=" + checkIn +
                ", checkOut=" + checkOut +
                ", totalPrice=" + totalPrice +
                '}';
    }

}

