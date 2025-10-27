package com.uniquindio.edu.co.application.services;

import com.uniquindio.edu.co.application.models.Courier;
import com.uniquindio.edu.co.application.repositories.ICourierRepository;

import java.util.List;
import java.util.Optional;

public class CourierService {
    private ICourierRepository courierRepository;

    public CourierService(ICourierRepository courierRepository) {
        this.courierRepository = courierRepository;
    }

    public void addCourier(Courier courier) {
        courierRepository.add(courier);
    }

    public void updateCourier(Courier courier) {
        courierRepository.update(courier);
    }

    public Optional<Courier> findCourierById(String id) {
        return courierRepository.findById(id);
    }

    public List<Courier> getAllCouriers() {
        return courierRepository.list();
    }

    public List<Courier> getAvailableCouriers() {
        return courierRepository.findByAvailability("AVAILABLE");
    }
}

