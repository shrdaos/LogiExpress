package com.uniquindio.edu.co.application.models;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class UserNew {
    private String id;
    private String fullName;
    private String email;
    private String phone;
    private String password;
    private List<Address> frequentAddresses;
    private List<Shipment> shipments;

    public UserNew(String fullName, String email, String phone, String password) {
        this.id = UUID.randomUUID().toString();
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.password = password;
        this.frequentAddresses = new ArrayList<>();
        this.shipments = new ArrayList<>();
    }

    public UserNew(String id, String fullName, String email, String phone, String password) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.password = password;
        this.frequentAddresses = new ArrayList<>();
        this.shipments = new ArrayList<>();
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public List<Address> getFrequentAddresses() {
        return frequentAddresses;
    }

    public void setFrequentAddresses(List<Address> frequentAddresses) {
        this.frequentAddresses = frequentAddresses;
    }

    public List<Shipment> getShipments() {
        return shipments;
    }

    public void setShipments(List<Shipment> shipments) {
        this.shipments = shipments;
    }

    public boolean isMatchCredentials(String email, String password) {
        return this.email.equals(email) && this.password.equals(password);
    }

    // Business methods as per the diagram
    public void register() {
        // Registration logic
        System.out.println("User registered: " + fullName);
    }

    public void login() {
        // Login logic
        System.out.println("User logged in: " + email);
    }

    public void updateProfile(String fullName, String phone) {
        if (fullName != null && !fullName.isBlank()) {
            this.fullName = fullName;
        }
        if (phone != null && !phone.isBlank()) {
            this.phone = phone;
        }
    }

    public void addShipment(Shipment shipment) {
        shipments.add(shipment);
    }

    public void downloadReport(String format) {
        // Report generation logic
        System.out.println("Downloading report in " + format + " format for user: " + email);
    }

    @Override
    public String toString() {
        return "User{" +
                "id='" + id + '\'' +
                ", fullName='" + fullName + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                '}';
    }
}

