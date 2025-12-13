package org.example.entities;

public class Room {
    private final int roomNumber;
    private RoomType type;
    private int pricePerNight;

    public Room(int roomNumber, RoomType type, int pricePerNight) {
        if (pricePerNight <= 0)
            throw new IllegalArgumentException("Invalid price");
        this.roomNumber = roomNumber;
        this.type = type;
        this.pricePerNight = pricePerNight;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public RoomType getType() {
        return type;
    }

    public int getPricePerNight() {
        return pricePerNight;
    }

    public void updateRoom(RoomType type, int price) {
        this.type = type;
        this.pricePerNight = price;
    }

    @Override
    public String toString() {
        return "Room{" +
                "roomNumber=" + roomNumber +
                ", type=" + type +
                ", pricePerNight=" + pricePerNight +
                '}';
    }
}
