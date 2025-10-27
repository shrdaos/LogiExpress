package com.uniquindio.edu.co.application.repositories;

import com.uniquindio.edu.co.application.models.Shipment;

import java.util.Date;
import java.util.List;
import java.util.Optional;

public interface IShipmentRepository {
    void add(Shipment shipment);
    void update(Shipment shipment);
    Optional<Shipment> findById(String id);
    List<Shipment> list();
    List<Shipment> findByUserId(String userId);
    List<Shipment> findByDateRange(Date start, Date end);
    List<Shipment> findByStatus(String status);
}

