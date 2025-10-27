package com.uniquindio.edu.co.application.strategies;

import com.uniquindio.edu.co.application.dtos.ShipmentDTO;
import com.uniquindio.edu.co.application.models.Money;

public class PriorityDecorator implements BaseRateDecorator {
    private final double prioritySurcharge = 5.0; // $5 priority surcharge

    @Override
    public Money compute(ShipmentDTO shipmentDTO) {
        return new Money(prioritySurcharge);
    }
}

