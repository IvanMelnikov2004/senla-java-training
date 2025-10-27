package com.senla.hoteladmin.repository.impl;


import com.senla.hoteladmin.model.HotelService;
import com.senla.hoteladmin.repository.HotelServiceRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryHotelServiceRepository implements HotelServiceRepository {

    private final Map<String, HotelService> services = new ConcurrentHashMap<>();

    @Override
    public void save(HotelService service) {
        services.put(service.getName(), service);
    }

    @Override
    public Optional<HotelService> findByName(String name) {
        return Optional.ofNullable(services.get(name));
    }

    @Override
    public List<HotelService> findAll() {
        return new ArrayList<>(services.values());
    }
}