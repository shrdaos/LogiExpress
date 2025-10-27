package com.uniquindio.edu.co.application.services;

import com.uniquindio.edu.co.application.dtos.RateDTO;
import com.uniquindio.edu.co.application.dtos.ShipmentDTO;
import com.uniquindio.edu.co.application.models.*;
import com.uniquindio.edu.co.application.repositories.IUserRepository;

import java.util.List;
import java.util.Optional;

public class UserService {
    private IUserRepository userRepository;

    public UserService(IUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserNew createUser(String fullName, String email, String phone, String password) {
        UserNew user = new UserNew(fullName, email, phone, password);
        userRepository.add(user);
        return user;
    }

    public void updateUser(UserNew user) {
        userRepository.update(user);
    }

    public Optional<UserNew> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    public Optional<UserNew> getUserById(String userId) {
        return userRepository.findById(userId);
    }

    public List<UserNew> getAllUsers() {
        return userRepository.list();
    }

    // These methods would typically use ShipmentService
    public RateDTO quoteShipment(ShipmentDTO shipmentDTO) {
        // This would delegate to ShipmentService
        return null;
    }

    public ShipmentDTO createShipment(ShipmentDTO shipmentDTO) {
        // This would delegate to ShipmentService
        return null;
    }

    public void cancelShipment(String shipmentId) {
        // This would delegate to ShipmentService
    }

    public List<Shipment> getHistory(String userId) {
        // This would delegate to ShipmentService
        return null;
    }
}

