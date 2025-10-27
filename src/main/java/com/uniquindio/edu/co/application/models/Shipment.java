package com.uniquindio.edu.co.application.models;

import com.uniquindio.edu.co.application.models.enums.ShipmentStatus;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

public class Shipment {
    private String id;
    private Date createdAt;
    private Date estimatedDelivery;
    private Weight weight;
    private Dimensions dimensions;
    private Money cost;
    private ShipmentStatus status;
    private Address origin;
    private Address destination;
    private Courier assignedCourier;
    private List<AdditionalService> services;
    private Payment payment;
    private UserNew user;

    public Shipment(Address origin, Address destination, Weight weight, Dimensions dimensions) {
        this.id = UUID.randomUUID().toString();
        this.createdAt = new Date();
        this.origin = origin;
        this.destination = destination;
        this.weight = weight;
        this.dimensions = dimensions;
        this.status = ShipmentStatus.PENDING;
        this.services = new ArrayList<>();
    }

    public Shipment(String id, Date createdAt, Date estimatedDelivery, Weight weight, Dimensions dimensions,
                   Money cost, ShipmentStatus status) {
        this.id = id;
        this.createdAt = createdAt;
        this.estimatedDelivery = estimatedDelivery;
        this.weight = weight;
        this.dimensions = dimensions;
        this.cost = cost;
        this.status = status;
        this.services = new ArrayList<>();
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public Date getEstimatedDelivery() {
        return estimatedDelivery;
    }

    public void setEstimatedDelivery(Date estimatedDelivery) {
        this.estimatedDelivery = estimatedDelivery;
    }

    public Weight getWeight() {
        return weight;
    }

    public void setWeight(Weight weight) {
        this.weight = weight;
    }

    public Dimensions getDimensions() {
        return dimensions;
    }

    public void setDimensions(Dimensions dimensions) {
        this.dimensions = dimensions;
    }

    public Money getCost() {
        return cost;
    }

    public void setCost(Money cost) {
        this.cost = cost;
    }

    public ShipmentStatus getStatus() {
        return status;
    }

    public void setStatus(ShipmentStatus status) {
        this.status = status;
    }

    public Address getOrigin() {
        return origin;
    }

    public void setOrigin(Address origin) {
        this.origin = origin;
    }

    public Address getDestination() {
        return destination;
    }

    public void setDestination(Address destination) {
        this.destination = destination;
    }

    public Courier getAssignedCourier() {
        return assignedCourier;
    }

    public void setAssignedCourier(Courier assignedCourier) {
        this.assignedCourier = assignedCourier;
    }

    public List<AdditionalService> getServices() {
        return services;
    }

    public void setServices(List<AdditionalService> services) {
        this.services = services;
    }

    public Payment getPayment() {
        return payment;
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    public UserNew getUser() {
        return user;
    }

    public void setUser(UserNew user) {
        this.user = user;
    }

    // Business methods
    public void addAdditionalService(AdditionalService service) {
        if (!services.contains(service)) {
            services.add(service);
            if (cost != null) {
                cost = cost.add(service.getCost());
            }
        }
    }

    public void updateStatus(ShipmentStatus newStatus) {
        this.status = newStatus;
    }

    public void cancel() throws Exception {
        if (status == ShipmentStatus.DELIVERED) {
            throw new Exception("Cannot cancel a delivered shipment");
        }
        this.status = ShipmentStatus.CANCELLED;
    }

    public String getDetails() {
        StringBuilder details = new StringBuilder();
        details.append("Shipment ID: ").append(id).append("\n");
        details.append("Status: ").append(status).append("\n");
        details.append("From: ").append(origin != null ? origin.getStreet() : "N/A").append("\n");
        details.append("To: ").append(destination != null ? destination.getStreet() : "N/A").append("\n");
        details.append("Weight: ").append(weight).append("\n");
        details.append("Cost: ").append(cost != null ? cost : "Not calculated");
        return details.toString();
    }

    @Override
    public String toString() {
        return "Shipment{" +
                "id='" + id + '\'' +
                ", status=" + status +
                ", cost=" + cost +
                '}';
    }
}

