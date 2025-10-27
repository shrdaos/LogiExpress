package com.uniquindio.edu.co.application.repositories.impl;

import com.uniquindio.edu.co.application.models.Shipment;
import com.uniquindio.edu.co.application.repositories.IShipmentRepository;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class ShipmentRepository implements IShipmentRepository {
    private List<Shipment> shipments;

    public ShipmentRepository() {
        this.shipments = new ArrayList<>();
    }

    @Override
    public void add(Shipment shipment) {
        shipments.add(shipment);
    }

    @Override
    public void update(Shipment shipment) {
        for (int i = 0; i < shipments.size(); i++) {
            if (shipments.get(i).getId().equals(shipment.getId())) {
                shipments.set(i, shipment);
                return;
            }
        }
    }

    @Override
    public Optional<Shipment> findById(String id) {
        return shipments.stream()
                .filter(s -> s.getId().equals(id))
                .findFirst();
    }

    @Override
    public List<Shipment> list() {
        return new ArrayList<>(shipments);
    }

    @Override
    public List<Shipment> findByUserId(String userId) {
        return shipments.stream()
                .filter(s -> s.getUser() != null && s.getUser().getId().equals(userId))
                .collect(Collectors.toList());
    }

    @Override
    public List<Shipment> findByDateRange(Date start, Date end) {
        return shipments.stream()
                .filter(s -> s.getCreatedAt().after(start) && s.getCreatedAt().before(end))
                .collect(Collectors.toList());
    }

    @Override
    public List<Shipment> findByStatus(String status) {
        return shipments.stream()
                .filter(s -> s.getStatus().toString().equals(status))
                .collect(Collectors.toList());
    }
}

