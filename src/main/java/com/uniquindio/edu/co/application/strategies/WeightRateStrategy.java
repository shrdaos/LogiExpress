package com.uniquindio.edu.co.application.strategies;

import com.uniquindio.edu.co.application.dtos.ShipmentDTO;
import com.uniquindio.edu.co.application.models.Money;

public class WeightRateStrategy implements IRateStrategy {
    private final double costPerKg = 1.5; // $1.50 per kg

    @Override
    public Money compute(ShipmentDTO shipmentDTO) {
        if (shipmentDTO.getWeight() == null) {
            return new Money(0);
        }
        double weightInKg = shipmentDTO.getWeight().getValueInKg();
        double cost = weightInKg * costPerKg;
        return new Money(cost);
    }
}

