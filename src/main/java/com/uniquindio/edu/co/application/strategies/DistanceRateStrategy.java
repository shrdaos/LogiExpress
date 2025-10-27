package com.uniquindio.edu.co.application.strategies;

import com.uniquindio.edu.co.application.dtos.ShipmentDTO;
import com.uniquindio.edu.co.application.models.Money;

public class DistanceRateStrategy implements IRateStrategy {
    private final double costPerKm = 0.5; // $0.50 per kilometer

    @Override
    public Money compute(ShipmentDTO shipmentDTO) {
        // Simulate distance calculation - in real implementation, 
        // calculate based on address coordinates
        double distance = 10.0; // Default 10 km
        double cost = distance * costPerKm;
        return new Money(cost);
    }
}

