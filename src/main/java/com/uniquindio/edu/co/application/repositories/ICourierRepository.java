package com.uniquindio.edu.co.application.repositories;

import com.uniquindio.edu.co.application.models.Courier;

import java.util.List;
import java.util.Optional;

public interface ICourierRepository {
    void add(Courier courier);
    void update(Courier courier);
    Optional<Courier> findById(String id);
    List<Courier> list();
    List<Courier> findByAvailability(String availability);
}

