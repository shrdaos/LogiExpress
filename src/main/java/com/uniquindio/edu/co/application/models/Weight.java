package com.uniquindio.edu.co.application.models;

public class Weight {
    private double value; // in kilograms
    private Unit unit;

    public enum Unit {
        KG, GRAM
    }

    public Weight(double value, Unit unit) {
        this.value = value;
        this.unit = unit;
    }

    public double getValue() {
        return value;
    }

    public void setValue(double value) {
        this.value = value;
    }

    public Unit getUnit() {
        return unit;
    }

    public void setUnit(Unit unit) {
        this.unit = unit;
    }

    public double getValueInKg() {
        if (unit == Unit.KG) {
            return value;
        }
        return value / 1000.0;
    }

    @Override
    public String toString() {
        return value + " " + unit.name().toLowerCase();
    }
}

