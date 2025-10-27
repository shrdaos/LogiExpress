package com.uniquindio.edu.co.application.models;

import java.util.List;

public class Admin extends UserNew {
    
    public Admin(String fullName, String email, String phone, String password) {
        super(fullName, email, phone, password);
    }

    public Admin(String id, String fullName, String email, String phone, String password) {
        super(id, fullName, email, phone, password);
    }

    public void manageUsers() {
        System.out.println("Managing users...");
    }

    public void manageCouriers() {
        System.out.println("Managing couriers...");
    }

    public void assignShipment(String shipmentId, String courierId) {
        System.out.println("Assigning shipment " + shipmentId + " to courier " + courierId);
    }

    public void viewMetrics() {
        System.out.println("Viewing system metrics...");
    }

    @Override
    public String toString() {
        return "Admin{" +
                "id='" + getId() + '\'' +
                ", fullName='" + getFullName() + '\'' +
                ", email='" + getEmail() + '\'' +
                '}';
    }
}

