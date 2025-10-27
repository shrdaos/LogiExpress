package com.uniquindio.edu.co.application.repositories.impl;

import com.uniquindio.edu.co.application.models.UserNew;
import com.uniquindio.edu.co.application.repositories.IUserRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserRepository implements IUserRepository {
    private List<UserNew> users;

    public UserRepository() {
        this.users = new ArrayList<>();
    }

    @Override
    public void add(UserNew user) {
        users.add(user);
    }

    @Override
    public void update(UserNew user) {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getId().equals(user.getId())) {
                users.set(i, user);
                return;
            }
        }
    }

    @Override
    public void delete(String userId) {
        users.removeIf(user -> user.getId().equals(userId));
    }

    @Override
    public Optional<UserNew> findById(String userId) {
        return users.stream()
                .filter(user -> user.getId().equals(userId))
                .findFirst();
    }

    @Override
    public List<UserNew> list() {
        return new ArrayList<>(users);
    }

    @Override
    public Optional<UserNew> findByEmail(String email) {
        return users.stream()
                .filter(user -> user.getEmail().equals(email))
                .findFirst();
    }
}

