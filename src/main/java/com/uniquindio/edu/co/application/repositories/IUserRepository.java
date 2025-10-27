package com.uniquindio.edu.co.application.repositories;

import com.uniquindio.edu.co.application.models.UserNew;

import java.util.List;
import java.util.Optional;

public interface IUserRepository {
    void add(UserNew user);
    void update(UserNew user);
    void delete(String userId);
    Optional<UserNew> findById(String userId);
    List<UserNew> list();
    Optional<UserNew> findByEmail(String email);
}

