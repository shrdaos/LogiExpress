package com.uniquindio.edu.co.application.models;

import java.util.UUID;

public class AdditionalService {
    private String id;
    private String name;
    private Money cost;

    public AdditionalService(String name, Money cost) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.cost = cost;
    }

    public AdditionalService(String id, String name, Money cost) {
        this.id = id;
        this.name = name;
        this.cost = cost;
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

    public Money getCost() {
        return cost;
    }

    public void setCost(Money cost) {
        this.cost = cost;
    }

    public Money apply(Money base) {
        return base.add(this.cost);
    }

    @Override
    public String toString() {
        return "AdditionalService{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", cost=" + cost +
                '}';
    }
}

