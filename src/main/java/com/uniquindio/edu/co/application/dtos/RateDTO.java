package com.uniquindio.edu.co.application.dtos;

import com.uniquindio.edu.co.application.models.Money;

import java.util.HashMap;
import java.util.Map;

public class RateDTO {
    private Money total;
    private Map<String, Money> components;

    public RateDTO() {
        this.components = new HashMap<>();
    }

    public RateDTO(Money total) {
        this.total = total;
        this.components = new HashMap<>();
    }

    public Money getTotal() {
        return total;
    }

    public void setTotal(Money total) {
        this.total = total;
    }

    public Map<String, Money> getComponents() {
        return components;
    }

    public void setComponents(Map<String, Money> components) {
        this.components = components;
    }

    public void addComponent(String name, Money amount) {
        components.put(name, amount);
    }

    @Override
    public String toString() {
        return "RateDTO{" +
                "total=" + total +
                ", components=" + components +
                '}';
    }
}

