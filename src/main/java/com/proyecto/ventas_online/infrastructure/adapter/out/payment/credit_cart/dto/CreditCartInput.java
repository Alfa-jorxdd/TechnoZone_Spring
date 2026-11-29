package com.proyecto.ventas_online.infrastructure.adapter.out.payment.credit_cart.dto;

import com.proyecto.ventas_online.application.ports.out.payment.input.PaymentInput;
import com.proyecto.ventas_online.domain.exception.payment.InvalidPaymentInputException;
import com.proyecto.ventas_online.domain.model.PaymentMethod;

public record CreditCartInput(
        String bankAccount,
        String dni
) implements PaymentInput {

    public CreditCartInput {
        if (bankAccount == null || !bankAccount.matches("\\d{10}")) {
            throw new InvalidPaymentInputException("La cuenta debe tener 10 dígitos");
        }
        if (dni == null || !dni.matches("\\d{8}")) {
            throw new InvalidPaymentInputException("El DNI debe tener 8 dígitos");
        }
    }
    @Override
    public PaymentMethod method() {
        return PaymentMethod.CREDIT_CARD;
    }
}
