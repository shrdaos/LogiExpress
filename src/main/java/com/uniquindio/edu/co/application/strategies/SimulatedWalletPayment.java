package com.uniquindio.edu.co.application.strategies;

import com.uniquindio.edu.co.application.dtos.PaymentDTO;
import com.uniquindio.edu.co.application.models.enums.PaymentResult;

public class SimulatedWalletPayment implements IPaymentStrategy {
    @Override
    public PaymentResult pay(PaymentDTO paymentDTO) {
        // Simulate wallet payment processing
        System.out.println("Processing wallet payment for: " + paymentDTO.getAmount());
        // In a real implementation, this would call a wallet service
        return PaymentResult.SUCCESS;
    }
}

