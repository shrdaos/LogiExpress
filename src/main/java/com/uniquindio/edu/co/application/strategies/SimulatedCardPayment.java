package com.uniquindio.edu.co.application.strategies;

import com.uniquindio.edu.co.application.dtos.PaymentDTO;
import com.uniquindio.edu.co.application.models.enums.PaymentResult;

public class SimulatedCardPayment implements IPaymentStrategy {
    @Override
    public PaymentResult pay(PaymentDTO paymentDTO) {
        // Simulate card payment processing
        System.out.println("Processing card payment for: " + paymentDTO.getAmount());
        // In a real implementation, this would call a payment gateway
        return PaymentResult.SUCCESS;
    }
}

