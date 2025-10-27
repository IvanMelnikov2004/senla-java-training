package com.senla.hoteladmin.service;

import com.senla.hoteladmin.model.Room;
import com.senla.hoteladmin.model.RoomStatus;
import com.senla.hoteladmin.repository.RoomRepository;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class RoomService {
    private final RoomRepository roomRepository;

    public RoomService(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    public void checkIn(int roomNumber) {
        Room room = findRoomOrThrow(roomNumber);

        if (room.getStatus() != RoomStatus.AVAILABLE) {
            throw new IllegalStateException("Cannot check in to room " + roomNumber +
                    ". Status: " + room.getStatus());
        }

        room.setStatus(RoomStatus.OCCUPIED);
        roomRepository.save(room);
    }

    public void checkOut(int roomNumber) {
        Room room = findRoomOrThrow(roomNumber);

        if (room.getStatus() != RoomStatus.OCCUPIED) {
            throw new IllegalStateException("Cannot check out from room " + roomNumber +
                    ". Status: " + room.getStatus());
        }

        room.setStatus(RoomStatus.AVAILABLE);
        roomRepository.save(room);
    }

    public void setRoomStatus(int roomNumber, RoomStatus newStatus) {
        Room room = findRoomOrThrow(roomNumber);

        if (room.getStatus() == RoomStatus.OCCUPIED) {
            throw new IllegalStateException("Cannot change status of occupied room " + roomNumber +
                    ". Please check out the guest first.");
        }

        if (newStatus == RoomStatus.OCCUPIED) {
            throw new IllegalArgumentException("Use checkIn() for room occupation.");
        }

        room.setStatus(newStatus);
        roomRepository.save(room);
    }

    public void changeRoomPrice(int roomNumber, BigDecimal newPrice) {
        if (newPrice == null || newPrice.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Price must be positive.");
        }

        Room room = findRoomOrThrow(roomNumber);
        room.setPrice(newPrice);
        roomRepository.save(room);
    }

    public void addRoom(Room room) {
        if (roomRepository.findByNumber(room.getNumber()).isPresent()) {
            throw new IllegalArgumentException("Room " + room.getNumber() + " already exists.");
        }
        roomRepository.save(room);
    }

    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    public Optional<Room> getRoomByNumber(int roomNumber) {
        return roomRepository.findByNumber(roomNumber);
    }

    private Room findRoomOrThrow(int roomNumber) {
        return roomRepository.findByNumber(roomNumber)
                .orElseThrow(() -> new IllegalArgumentException("Room " + roomNumber + " not found."));
    }
}