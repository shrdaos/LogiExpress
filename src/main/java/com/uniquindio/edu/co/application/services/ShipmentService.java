package com.uniquindio.edu.co.application.services;

import com.uniquindio.edu.co.application.models.*;
import com.uniquindio.edu.co.application.models.enums.ShipmentStatus;
import com.uniquindio.edu.co.application.repositories.ICourierRepository;
import com.uniquindio.edu.co.application.repositories.IShipmentRepository;

import java.util.List;
import java.util.Optional;

public class ShipmentService {
    private IShipmentRepository shipmentRepository;
    private ICourierRepository courierRepository;

    public ShipmentService(IShipmentRepository shipmentRepository, ICourierRepository courierRepository) {
        this.shipmentRepository = shipmentRepository;
        this.courierRepository = courierRepository;
    }

    public Shipment create(Address origin, Address destination, Weight weight, Dimensions dimensions, UserNew user) {
        Shipment shipment = new Shipment(origin, destination, weight, dimensions);
        shipment.setUser(user);
        shipmentRepository.add(shipment);
        return shipment;
    }

    public void updateStatus(String shipmentId, String status) {
        Optional<Shipment> shipmentOpt = shipmentRepository.findById(shipmentId);
        if (shipmentOpt.isPresent()) {
            Shipment shipment = shipmentOpt.get();
            // Convert string status to ShipmentStatus enum
            try {
                ShipmentStatus newStatus = ShipmentStatus.valueOf(status.toUpperCase());
                shipment.updateStatus(newStatus);
                shipmentRepository.update(shipment);
            } catch (IllegalArgumentException e) {
                System.err.println("Invalid status: " + status);
            }
        }
    }

    public void assignCourier(String shipmentId, String courierId) {
        Optional<Shipment> shipmentOpt = shipmentRepository.findById(shipmentId);
        Optional<Courier> courierOpt = courierRepository.findById(courierId);
        
        if (shipmentOpt.isPresent() && courierOpt.isPresent()) {
            Shipment shipment = shipmentOpt.get();
            Courier courier = courierOpt.get();
            
            shipment.setAssignedCourier(courier);
            courier.assignShipment(shipment);
            
            shipmentRepository.update(shipment);
            courierRepository.update(courier);
        }
    }

    public List<Shipment> filterShipments(Object filter) {
        // Filter shipments based on criteria
        return shipmentRepository.list();
    }

    public Optional<Shipment> getShipmentById(String shipmentId) {
        return shipmentRepository.findById(shipmentId);
    }

    public List<Shipment> getAllShipments() {
        return shipmentRepository.list();
    }

    public List<Shipment> getShipmentsByUser(String userId) {
        return shipmentRepository.findByUserId(userId);
    }
}

