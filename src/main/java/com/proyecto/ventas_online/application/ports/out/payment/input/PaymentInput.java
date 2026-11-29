package com.proyecto.ventas_online.application.ports.out.payment.input;

import com.proyecto.ventas_online.domain.model.PaymentMethod;

public interface PaymentInput {
    PaymentMethod method();
}
