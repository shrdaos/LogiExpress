package com.uniquindio.edu.co.application.services;

import com.uniquindio.edu.co.application.models.Admin;
import com.uniquindio.edu.co.application.repositories.ICourierRepository;
import com.uniquindio.edu.co.application.repositories.IUserRepository;

import java.util.List;

public class AdminService {
    private IUserRepository userRepository;
    private ICourierRepository courierRepository;

    public AdminService(IUserRepository userRepository, ICourierRepository courierRepository) {
        this.userRepository = userRepository;
        this.courierRepository = courierRepository;
    }

    public void manageUsers() {
        System.out.println("Managing users...");
    }

    public void manageCouriers() {
        System.out.println("Managing couriers...");
    }

    public void generateMetrics() {
        System.out.println("Generating system metrics...");
    }

    public List<Admin> getAllAdmins() {
        return userRepository.list().stream()
                .filter(user -> user instanceof Admin)
                .map(user -> (Admin) user)
                .collect(java.util.stream.Collectors.toList());
    }
}

