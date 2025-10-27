package com.senla.hoteladmin.repository;


import com.senla.hoteladmin.model.Room;
import java.util.List;
import java.util.Optional;

public interface RoomRepository {

    /**
     * Сохраняет номер (добавляет новый или обновляет существующий).
     */
    void save(Room room);

    /**
     * Находит номер по его ID (номеру).
     */
    Optional<Room> findByNumber(int number);

    /**
     * Возвращает список всех номеров.
     */
    List<Room> findAll();
}