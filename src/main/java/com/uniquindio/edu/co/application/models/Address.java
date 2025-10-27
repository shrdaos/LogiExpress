package com.uniquindio.edu.co.application.models;

import java.util.UUID;

public class Address {
    private String id;
    private String alias;
    private String street;
    private String city;
    private Coordinates coords;

    public Address(String alias, String street, String city, Coordinates coords) {
        this.id = UUID.randomUUID().toString();
        this.alias = alias;
        this.street = street;
        this.city = city;
        this.coords = coords;
    }

    public Address(String id, String alias, String street, String city, Coordinates coords) {
        this.id = id;
        this.alias = alias;
        this.street = street;
        this.city = city;
        this.coords = coords;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getAlias() {
        return alias;
    }

    public void setAlias(String alias) {
        this.alias = alias;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public Coordinates getCoords() {
        return coords;
    }

    public void setCoords(Coordinates coords) {
        this.coords = coords;
    }

    public void update(String alias, String street, String city) {
        if (alias != null && !alias.isBlank()) {
            this.alias = alias;
        }
        if (street != null && !street.isBlank()) {
            this.street = street;
        }
        if (city != null && !city.isBlank()) {
            this.city = city;
        }
    }

    @Override
    public String toString() {
        return "Address{" +
                "id='" + id + '\'' +
                ", alias='" + alias + '\'' +
                ", street='" + street + '\'' +
                ", city='" + city + '\'' +
                ", coords=" + coords +
                '}';
    }
}

