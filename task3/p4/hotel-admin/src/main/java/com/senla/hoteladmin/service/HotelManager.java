package com.senla.hoteladmin.service;

import com.senla.hoteladmin.model.HotelService;
import com.senla.hoteladmin.model.Room;
import com.senla.hoteladmin.model.RoomStatus;
import java.math.BigDecimal;
import java.util.List;

public class HotelManager {
    private final RoomService roomService;
    private final HotelServiceService hotelServiceService;

    public HotelManager(RoomService roomService, HotelServiceService hotelServiceService) {
        this.roomService = roomService;
        this.hotelServiceService = hotelServiceService;
    }

    public void checkIn(int roomNumber) {
        try {
            roomService.checkIn(roomNumber);
            System.out.println("✅ Guest checked into room " + roomNumber);
        } catch (Exception e) {
            System.err.println("❌ Check-in failed for room " + roomNumber + ": " + e.getMessage());
            throw e;
        }
    }

    public void checkOut(int roomNumber) {
        try {
            roomService.checkOut(roomNumber);


            Room currentRoom = roomService.getRoomByNumber(roomNumber)
                    .orElseThrow(() -> new IllegalStateException("Room not found after checkout"));

            if (currentRoom.getStatus() == RoomStatus.MAINTENANCE) {
                System.out.println("⚠️  Attention: Room " + roomNumber + " was under maintenance.");
            }

            System.out.println("✅ Guest checked out from room " + roomNumber);
        } catch (Exception e) {
            System.err.println("❌ Check-out failed for room " + roomNumber + ": " + e.getMessage());
            throw e;
        }
    }

    public void setRoomStatus(int roomNumber, RoomStatus newStatus) {
        try {
            roomService.setRoomStatus(roomNumber, newStatus);
            System.out.println("✅ Room " + roomNumber + " status changed to " + newStatus);
        } catch (Exception e) {
            System.err.println("❌ Status change failed for room " + roomNumber + ": " + e.getMessage());
            throw e;
        }
    }

    public void changeRoomPrice(int roomNumber, BigDecimal newPrice) {
        try {
            roomService.changeRoomPrice(roomNumber, newPrice);
            System.out.println("✅ Room " + roomNumber + " price changed to " + newPrice);
        } catch (Exception e) {
            System.err.println("❌ Price change failed for room " + roomNumber + ": " + e.getMessage());
            throw e;
        }
    }

    public void changeServicePrice(String serviceName, BigDecimal newPrice) {
        try {
            hotelServiceService.changeServicePrice(serviceName, newPrice);
            System.out.println("✅ Service '" + serviceName + "' price changed to " + newPrice);
        } catch (Exception e) {
            System.err.println("❌ Service price change failed for '" + serviceName + "': " + e.getMessage());
            throw e;
        }
    }

    public void addRoom(Room room) {
        try {
            roomService.addRoom(room);
            System.out.println("✅ Added new room: " + room);
        } catch (Exception e) {
            System.err.println("❌ Room addition failed: " + e.getMessage());
            throw e;
        }
    }

    public void addHotelService(HotelService service) {
        try {
            hotelServiceService.addHotelService(service);
            System.out.println("✅ Added new service: " + service);
        } catch (Exception e) {
            System.err.println("❌ Service addition failed: " + e.getMessage());
            throw e;
        }
    }

    public void printAllRooms() {
        try {
            List<Room> rooms = roomService.getAllRooms();
            System.out.println("\n--- Current Room Inventory ---");
            rooms.forEach(room -> System.out.println("  " + room));
            System.out.println("Total rooms: " + rooms.size());
            System.out.println("-------------------------------");
        } catch (Exception e) {
            System.err.println("❌ Failed to retrieve rooms: " + e.getMessage());
        }
    }

    public void printAllServices() {
        try {
            List<HotelService> services = hotelServiceService.getAllServices();
            System.out.println("\n--- Available Hotel Services ---");
            services.forEach(service -> System.out.println("  " + service));
            System.out.println("Total services: " + services.size());
            System.out.println("----------------------------------");
        } catch (Exception e) {
            System.err.println("❌ Failed to retrieve services: " + e.getMessage());
        }
    }
}