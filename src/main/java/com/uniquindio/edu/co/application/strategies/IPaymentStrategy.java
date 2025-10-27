package com.uniquindio.edu.co.application.strategies;

import com.uniquindio.edu.co.application.dtos.PaymentDTO;
import com.uniquindio.edu.co.application.models.enums.PaymentResult;

public interface IPaymentStrategy {
    PaymentResult pay(PaymentDTO paymentDTO);
}

