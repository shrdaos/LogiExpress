package com.uniquindio.edu.co.application.strategies;

import com.uniquindio.edu.co.application.dtos.ShipmentDTO;
import com.uniquindio.edu.co.application.models.Money;

public class VolumeRateStrategy implements IRateStrategy {
    private final double costPerM3 = 10.0; // $10 per cubic meter

    @Override
    public Money compute(ShipmentDTO shipmentDTO) {
        if (shipmentDTO.getDimensions() == null) {
            return new Money(0);
        }
        double volumeInM3 = shipmentDTO.getDimensions().getVolumeInM3();
        double cost = volumeInM3 * costPerM3;
        return new Money(cost);
    }
}

