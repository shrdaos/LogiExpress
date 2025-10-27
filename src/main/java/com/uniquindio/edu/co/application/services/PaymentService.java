package com.uniquindio.edu.co.application.services;

import com.uniquindio.edu.co.application.dtos.PaymentDTO;
import com.uniquindio.edu.co.application.models.enums.PaymentResult;
import com.uniquindio.edu.co.application.repositories.IPaymentRepository;
import com.uniquindio.edu.co.application.strategies.IPaymentStrategy;

public class PaymentService {
    private IPaymentRepository paymentRepository;
    private IPaymentStrategy paymentStrategy;

    public PaymentService(IPaymentRepository paymentRepository, IPaymentStrategy paymentStrategy) {
        this.paymentRepository = paymentRepository;
        this.paymentStrategy = paymentStrategy;
    }

    public PaymentResult pay(PaymentDTO paymentDTO) {
        PaymentResult result = paymentStrategy.pay(paymentDTO);
        return result;
    }

    public void setPaymentStrategy(IPaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }
}

