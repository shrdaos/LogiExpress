package com.uniquindio.edu.co.application.models;

public class Dimensions {
    private double length; // cm
    private double width;  // cm
    private double height; // cm

    public Dimensions(double length, double width, double height) {
        this.length = length;
        this.width = width;
        this.height = height;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getVolume() {
        return length * width * height; // cubic cm
    }

    public double getVolumeInM3() {
        return getVolume() / 1000000.0; // convert cm³ to m³
    }

    @Override
    public String toString() {
        return "Dimensions{" +
                "length=" + length +
                ", width=" + width +
                ", height=" + height +
                '}';
    }
}

