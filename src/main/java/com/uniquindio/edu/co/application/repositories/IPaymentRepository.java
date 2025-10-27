package com.uniquindio.edu.co.application.repositories;

import com.uniquindio.edu.co.application.models.Payment;

import java.util.Date;
import java.util.List;

public interface IPaymentRepository {
    void add(Payment payment);
    List<Payment> list();
    List<Payment> listByDateRange(Date start, Date end);
    List<Payment> listByUserId(String userId);
}

