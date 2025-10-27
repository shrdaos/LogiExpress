package com.uniquindio.edu.co.application.dtos;

import com.uniquindio.edu.co.application.models.AdditionalService;
import com.uniquindio.edu.co.application.models.Dimensions;
import com.uniquindio.edu.co.application.models.Weight;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class ShipmentDTO {
    private String id;
    private String originAddressId;
    private String destinationAddressId;
    private Weight weight;
    private Dimensions dimensions;
    private List<AdditionalService> services;

    public ShipmentDTO() {
        this.id = UUID.randomUUID().toString();
        this.services = new ArrayList<>();
    }

    public ShipmentDTO(String originAddressId, String destinationAddressId, Weight weight, Dimensions dimensions) {
        this.id = UUID.randomUUID().toString();
        this.originAddressId = originAddressId;
        this.destinationAddressId = destinationAddressId;
        this.weight = weight;
        this.dimensions = dimensions;
        this.services = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getOriginAddressId() {
        return originAddressId;
    }

    public void setOriginAddressId(String originAddressId) {
        this.originAddressId = originAddressId;
    }

    public String getDestinationAddressId() {
        return destinationAddressId;
    }

    public void setDestinationAddressId(String destinationAddressId) {
        this.destinationAddressId = destinationAddressId;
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

    public List<AdditionalService> getServices() {
        return services;
    }

    public void setServices(List<AdditionalService> services) {
        this.services = services;
    }

    @Override
    public String toString() {
        return "ShipmentDTO{" +
                "id='" + id + '\'' +
                ", originAddressId='" + originAddressId + '\'' +
                ", destinationAddressId='" + destinationAddressId + '\'' +
                ", weight=" + weight +
                ", dimensions=" + dimensions +
                '}';
    }
}

