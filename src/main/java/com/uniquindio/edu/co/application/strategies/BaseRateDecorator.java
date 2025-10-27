package com.uniquindio.edu.co.application.strategies;

import com.uniquindio.edu.co.application.dtos.ShipmentDTO;
import com.uniquindio.edu.co.application.models.Money;

public interface BaseRateDecorator {
    Money compute(ShipmentDTO shipmentDTO);
}

