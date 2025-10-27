package com.senla.hoteladmin;

import com.senla.hoteladmin.repository.impl.InMemoryHotelServiceRepository;
import com.senla.hoteladmin.repository.impl.InMemoryRoomRepository;
import com.senla.hoteladmin.model.HotelService;
import com.senla.hoteladmin.model.Room;
import com.senla.hoteladmin.model.RoomStatus;
import com.senla.hoteladmin.repository.HotelServiceRepository;
import com.senla.hoteladmin.repository.RoomRepository;
import com.senla.hoteladmin.service.HotelManager;
import com.senla.hoteladmin.service.HotelServiceService;
import com.senla.hoteladmin.service.RoomService;
import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        // --- Composition Root ---
        RoomRepository roomRepository = new InMemoryRoomRepository();
        HotelServiceRepository serviceRepository = new InMemoryHotelServiceRepository();

        RoomService roomService = new RoomService(roomRepository);
        HotelServiceService hotelServiceService = new HotelServiceService(serviceRepository);

        HotelManager manager = new HotelManager(roomService, hotelServiceService);

        // --- Application Logic ---
        try {
            // Инициализация данных с BigDecimal
            manager.addRoom(new Room(101, new BigDecimal("1000.00"), RoomStatus.AVAILABLE));
            manager.addRoom(new Room(102, new BigDecimal("1200.00"), RoomStatus.AVAILABLE));
            manager.addRoom(new Room(201, new BigDecimal("1500.00"), RoomStatus.AVAILABLE));
            manager.addRoom(new Room(202, new BigDecimal("1800.00"), RoomStatus.AVAILABLE));

            manager.addHotelService(new HotelService("Wi-Fi", new BigDecimal("100.00")));
            manager.addHotelService(new HotelService("Breakfast", new BigDecimal("500.00")));
        } catch (Exception e) {
            System.err.println("Initialization error: " + e.getMessage());
        }

        manager.printAllRooms();
        manager.printAllServices();

        // Демонстрация функционала
        try {
            // 1. Заселение
            manager.checkIn(101);
            manager.checkIn(201);

            // 2. Изменение статуса свободной комнаты
            manager.setRoomStatus(102, RoomStatus.MAINTENANCE);

            // 3. Попытка изменить статус занятой комнаты
            try {
                manager.setRoomStatus(101, RoomStatus.MAINTENANCE); // Ошибка - комната занята
            } catch (Exception e) {
                System.err.println("ОШИБКА: " + e.getMessage());
            }

            // 4. Попытки заселения (должны завершиться ошибкой)
            try {
                manager.checkIn(101); // Уже занят
            } catch (Exception e) {
                System.err.println("ОШИБКА: " + e.getMessage());
            }
            try {
                manager.checkIn(102); // На обслуживании
            } catch (Exception e) {
                System.err.println("ОШИБКА: " + e.getMessage());
            }

            // 5. Изменение цен с BigDecimal
            manager.changeRoomPrice(202, new BigDecimal("1600.00"));
            manager.changeServicePrice("Wi-Fi", new BigDecimal("150.00"));

            // 6. Выселение
            manager.checkOut(101);

            // 7. Теперь можно изменить статус выселенной комнаты
            manager.setRoomStatus(101, RoomStatus.MAINTENANCE);

            manager.printAllRooms();

        } catch (Exception e) {
            System.err.println("Final operations completed with errors");
        }
    }
}