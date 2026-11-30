package com.proyecto.ventas_online.infrastructure.adapter.in.controllers;

import com.proyecto.ventas_online.application.ports.out.payment.input.PaymentInput;
import com.proyecto.ventas_online.application.ports.in.purchase.*;
import com.proyecto.ventas_online.infrastructure.adapter.in.controllers.api.PurchaseApi;
import com.proyecto.ventas_online.infrastructure.dto.purchase.CheckoutResultResponse;
import com.proyecto.ventas_online.infrastructure.dto.purchase.PurchaseResponse;
import com.proyecto.ventas_online.infrastructure.dto.purchase.SaleResponse;
import com.proyecto.ventas_online.infrastructure.adapter.out.persistence.inmemory.mappers.PurchaseMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class PurchaseController implements PurchaseApi {

    private final CheckoutUseCase checkoutUseCase;
    private final ConfirmPurchaseUseCase confirmPurchaseUseCase;
    private final GetPurchaseUseCase getPurchaseUseCase;
    private final GetPurchaseHistoryUseCase getPurchaseHistoryUseCase;
    private final CancelPurchaseUseCase cancelPurchaseUseCase;
    private final GetAllPurchaseUseCase getAllPurchaseUseCase;
    private final PurchaseMapper mapper;

    @Override
    public CheckoutResultResponse checkout(PaymentInput input) {
        Objects.requireNonNull(input, "El método de pago es obligatorio");
        return mapper.toResponse(checkoutUseCase.checkout(input));
    }

    @Override
    public PurchaseResponse confirm(String transactionId) {
        if (transactionId == null || transactionId.isBlank()) {
            throw new IllegalArgumentException("La transacción es obligatoria");
        }
        return mapper.toResponse(confirmPurchaseUseCase.confirm(transactionId));
    }

    @Override
    public PurchaseResponse cancel(UUID idPurchase) {
        return mapper.toResponse(cancelPurchaseUseCase.cancel(idPurchase));
    }

    @Override
    public PurchaseResponse findById(UUID idPurchase) {
        return mapper.toResponse(getPurchaseUseCase.getById(idPurchase));
    }

    @Override
    public List<PurchaseResponse> getHistory() {
        return mapper.toResponse(getPurchaseHistoryUseCase.getHistory());
    }

    @Override
    public List<SaleResponse> findAll() {
        return getAllPurchaseUseCase.getAll().stream().map(mapper::toSaleResponse).toList();
    }
}
