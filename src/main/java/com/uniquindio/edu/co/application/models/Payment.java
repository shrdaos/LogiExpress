package com.uniquindio.edu.co.application.models;

import com.uniquindio.edu.co.application.models.enums.PaymentResult;

import java.util.Date;
import java.util.UUID;

public class Payment {
    private String id;
    private Money amount;
    private Date date;
    private String method;
    private PaymentResult result;
    private Shipment shipment;

    public Payment(Money amount, String method, Shipment shipment) {
        this.id = UUID.randomUUID().toString();
        this.amount = amount;
        this.date = new Date();
        this.method = method;
        this.result = PaymentResult.PENDING;
        this.shipment = shipment;
    }

    public Payment(String id, Money amount, Date date, String method, PaymentResult result) {
        this.id = id;
        this.amount = amount;
        this.date = date;
        this.method = method;
        this.result = result;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Money getAmount() {
        return amount;
    }

    public void setAmount(Money amount) {
        this.amount = amount;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public PaymentResult getResult() {
        return result;
    }

    public void setResult(PaymentResult result) {
        this.result = result;
    }

    public Shipment getShipment() {
        return shipment;
    }

    public void setShipment(Shipment shipment) {
        this.shipment = shipment;
    }

    public PaymentResult processPayment() {
        // Simulate payment processing
        // In a real implementation, this would call external payment services
        this.result = PaymentResult.SUCCESS;
        return this.result;
    }

    @Override
    public String toString() {
        return "Payment{" +
                "id='" + id + '\'' +
                ", amount=" + amount +
                ", date=" + date +
                ", method='" + method + '\'' +
                ", result=" + result +
                '}';
    }
}

