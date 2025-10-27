package com.senla.hoteladmin.service;

import com.senla.hoteladmin.model.HotelService;
import com.senla.hoteladmin.repository.HotelServiceRepository;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class HotelServiceService {
    private final HotelServiceRepository serviceRepository;

    public HotelServiceService(HotelServiceRepository serviceRepository) {
        this.serviceRepository = serviceRepository;
    }

    public void changeServicePrice(String serviceName, BigDecimal newPrice) {
        if (newPrice == null || newPrice.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }

        HotelService service = findServiceOrThrow(serviceName);
        service.setPrice(newPrice);
        serviceRepository.save(service);
    }

    public void addHotelService(HotelService service) {
        if (serviceRepository.findByName(service.getName()).isPresent()) {
            throw new IllegalArgumentException("Service '" + service.getName() + "' already exists.");
        }
        serviceRepository.save(service);
    }

    public List<HotelService> getAllServices() {
        return serviceRepository.findAll();
    }

    public Optional<HotelService> getServiceByName(String name) {
        return serviceRepository.findByName(name);
    }

    private HotelService findServiceOrThrow(String name) {
        return serviceRepository.findByName(name)
                .orElseThrow(() -> new IllegalArgumentException("Service '" + name + "' not found."));
    }
}