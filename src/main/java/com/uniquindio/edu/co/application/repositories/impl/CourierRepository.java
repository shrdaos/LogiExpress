package com.uniquindio.edu.co.application.repositories.impl;

import com.uniquindio.edu.co.application.models.Courier;
import com.uniquindio.edu.co.application.repositories.ICourierRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class CourierRepository implements ICourierRepository {
    private List<Courier> couriers;

    public CourierRepository() {
        this.couriers = new ArrayList<>();
    }

    @Override
    public void add(Courier courier) {
        couriers.add(courier);
    }

    @Override
    public void update(Courier courier) {
        for (int i = 0; i < couriers.size(); i++) {
            if (couriers.get(i).getId().equals(courier.getId())) {
                couriers.set(i, courier);
                return;
            }
        }
    }

    @Override
    public Optional<Courier> findById(String id) {
        return couriers.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst();
    }

    @Override
    public List<Courier> list() {
        return new ArrayList<>(couriers);
    }

    @Override
    public List<Courier> findByAvailability(String availability) {
        return couriers.stream()
                .filter(c -> c.getStatus().toString().equals(availability))
                .collect(Collectors.toList());
    }
}

