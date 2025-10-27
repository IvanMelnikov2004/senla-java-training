package com.senla.hoteladmin.repository;


import com.senla.hoteladmin.model.HotelService;
import java.util.List;
import java.util.Optional;

public interface HotelServiceRepository {

    void save(HotelService service);

    Optional<HotelService> findByName(String name);

    List<HotelService> findAll();
}