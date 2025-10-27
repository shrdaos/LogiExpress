package com.uniquindio.edu.co.application.models;

import java.util.HashMap;
import java.util.Map;

public class Rate {
    private Money base;
    private Money weightComponent;
    private Money volumeComponent;
    private Money prioritySurcharge;
    private Map<String, Money> extraCharges;

    public Rate() {
        this.extraCharges = new HashMap<>();
    }

    public Money getBase() {
        return base;
    }

    public void setBase(Money base) {
        this.base = base;
    }

    public Money getWeightComponent() {
        return weightComponent;
    }

    public void setWeightComponent(Money weightComponent) {
        this.weightComponent = weightComponent;
    }

    public Money getVolumeComponent() {
        return volumeComponent;
    }

    public void setVolumeComponent(Money volumeComponent) {
        this.volumeComponent = volumeComponent;
    }

    public Money getPrioritySurcharge() {
        return prioritySurcharge;
    }

    public void setPrioritySurcharge(Money prioritySurcharge) {
        this.prioritySurcharge = prioritySurcharge;
    }

    public Map<String, Money> getExtraCharges() {
        return extraCharges;
    }

    public void setExtraCharges(Map<String, Money> extraCharges) {
        this.extraCharges = extraCharges;
    }

    public Money getTotal() {
        Money total = new Money(0);
        if (base != null) total = total.add(base);
        if (weightComponent != null) total = total.add(weightComponent);
        if (volumeComponent != null) total = total.add(volumeComponent);
        if (prioritySurcharge != null) total = total.add(prioritySurcharge);
        for (Money charge : extraCharges.values()) {
            total = total.add(charge);
        }
        return total;
    }

    @Override
    public String toString() {
        return "Rate{" +
                "base=" + base +
                ", weightComponent=" + weightComponent +
                ", volumeComponent=" + volumeComponent +
                ", prioritySurcharge=" + prioritySurcharge +
                ", total=" + getTotal() +
                '}';
    }
}

