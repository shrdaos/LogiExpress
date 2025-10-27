package com.uniquindio.edu.co.application.models;

import com.uniquindio.edu.co.application.models.enums.Availability;
import com.uniquindio.edu.co.application.models.enums.ShipmentStatus;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class Courier {
    private String id;
    private String name;
    private String documentId;
    private String phone;
    private Availability status;
    private String coverageZone;
    private List<Shipment> assignedShipments;

    public Courier(String name, String documentId, String phone, String coverageZone) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.documentId = documentId;
        this.phone = phone;
        this.status = Availability.AVAILABLE;
        this.coverageZone = coverageZone;
        this.assignedShipments = new ArrayList<>();
    }

    public Courier(String id, String name, String documentId, String phone, Availability status, String coverageZone) {
        this.id = id;
        this.name = name;
        this.documentId = documentId;
        this.phone = phone;
        this.status = status;
        this.coverageZone = coverageZone;
        this.assignedShipments = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDocumentId() {
        return documentId;
    }

    public void setDocumentId(String documentId) {
        this.documentId = documentId;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Availability getStatus() {
        return status;
    }

    public void setStatus(Availability status) {
        this.status = status;
    }

    public String getCoverageZone() {
        return coverageZone;
    }

    public void setCoverageZone(String coverageZone) {
        this.coverageZone = coverageZone;
    }

    public List<Shipment> getAssignedShipments() {
        return assignedShipments;
    }

    public void setAssignedShipments(List<Shipment> assignedShipments) {
        this.assignedShipments = assignedShipments;
    }

    public void changeAvailability(Availability state) {
        this.status = state;
    }

    public List<Shipment> getActiveShipments() {
        return assignedShipments.stream()
                .filter(s -> s.getStatus() != ShipmentStatus.DELIVERED && s.getStatus() != ShipmentStatus.CANCELLED)
                .collect(Collectors.toList());
    }

    public void assignShipment(Shipment shipment) {
        if (!assignedShipments.contains(shipment)) {
            assignedShipments.add(shipment);
            if (status == Availability.AVAILABLE) {
                status = Availability.BUSY;
            }
        }
    }

    @Override
    public String toString() {
        return "Courier{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", documentId='" + documentId + '\'' +
                ", phone='" + phone + '\'' +
                ", status=" + status +
                ", coverageZone='" + coverageZone + '\'' +
                '}';
    }
}

