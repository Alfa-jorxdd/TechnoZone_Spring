package com.proyecto.ventas_online.application.ports.in.purchase;

import com.proyecto.ventas_online.application.ports.out.payment.input.PaymentInput;
import com.proyecto.ventas_online.infrastructure.dto.purchase.CheckoutResponse;

public interface CheckoutUseCase {
    CheckoutResponse checkout(PaymentInput input);
}
