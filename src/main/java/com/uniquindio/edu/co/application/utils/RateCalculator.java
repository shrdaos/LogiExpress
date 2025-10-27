package com.uniquindio.edu.co.application.utils;

import com.uniquindio.edu.co.application.dtos.RateDTO;
import com.uniquindio.edu.co.application.dtos.ShipmentDTO;
import com.uniquindio.edu.co.application.models.Money;
import com.uniquindio.edu.co.application.strategies.IRateStrategy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RateCalculator {
    private List<IRateStrategy> strategies;

    public RateCalculator() {
        this.strategies = new ArrayList<>();
    }

    public void addStrategy(IRateStrategy strategy) {
        strategies.add(strategy);
    }

    public RateDTO calculate(ShipmentDTO shipmentDTO) {
        Money total = new Money(0);
        Map<String, Money> components = new HashMap<>();

        for (IRateStrategy strategy : strategies) {
            Money cost = strategy.compute(shipmentDTO);
            total = total.add(cost);
            components.put(strategy.getClass().getSimpleName(), cost);
        }

        RateDTO rateDTO = new RateDTO(total);
        rateDTO.setComponents(components);
        return rateDTO;
    }
}

