package com.uniquindio.edu.co.application.strategies;

import com.uniquindio.edu.co.application.dtos.ShipmentDTO;
import com.uniquindio.edu.co.application.models.Money;

public class InsuranceDecorator implements BaseRateDecorator {
    private final double insuranceCost = 3.0; // $3 insurance cost

    @Override
    public Money compute(ShipmentDTO shipmentDTO) {
        return new Money(insuranceCost);
    }
}

