package com.proyecto.ventas_online.infrastructure.adapter.in.controllers.api;

import com.proyecto.ventas_online.application.ports.out.payment.input.PaymentInput;
import com.proyecto.ventas_online.infrastructure.dto.purchase.CheckoutResultResponse;
import com.proyecto.ventas_online.infrastructure.dto.purchase.PurchaseResponse;
import com.proyecto.ventas_online.infrastructure.dto.purchase.SaleResponse;
import org.springframework.validation.annotation.Validated;

import java.util.List;
import java.util.UUID;

@Validated
public interface PurchaseApi {
    CheckoutResultResponse checkout(PaymentInput input);
    PurchaseResponse confirm(String transactionId);
    PurchaseResponse cancel(UUID idPurchase);
    PurchaseResponse findById(UUID idPurchase);
    List<PurchaseResponse> getHistory();
    List<SaleResponse> findAll();
}
