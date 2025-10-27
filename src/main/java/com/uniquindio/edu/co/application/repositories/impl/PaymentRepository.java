package com.uniquindio.edu.co.application.repositories.impl;

import com.uniquindio.edu.co.application.models.Payment;
import com.uniquindio.edu.co.application.repositories.IPaymentRepository;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

public class PaymentRepository implements IPaymentRepository {
    private List<Payment> payments;

    public PaymentRepository() {
        this.payments = new ArrayList<>();
    }

    @Override
    public void add(Payment payment) {
        payments.add(payment);
    }

    @Override
    public List<Payment> list() {
        return new ArrayList<>(payments);
    }

    @Override
    public List<Payment> listByDateRange(Date start, Date end) {
        return payments.stream()
                .filter(p -> p.getDate().after(start) && p.getDate().before(end))
                .collect(Collectors.toList());
    }

    @Override
    public List<Payment> listByUserId(String userId) {
        return payments.stream()
                .filter(p -> p.getShipment() != null && 
                             p.getShipment().getUser() != null && 
                             p.getShipment().getUser().getId().equals(userId))
                .collect(Collectors.toList());
    }
}

