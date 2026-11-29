package com.proyecto.ventas_online.infrastructure.adapter.in.controllers.proxy;

import com.proyecto.ventas_online.application.ports.out.payment.input.PaymentInput;
import com.proyecto.ventas_online.infrastructure.adapter.in.controllers.api.PurchaseApi;
import com.proyecto.ventas_online.infrastructure.adapter.in.controllers.proxy.helper.AccessGuard;
import com.proyecto.ventas_online.infrastructure.dto.purchase.CheckoutResultResponse;
import com.proyecto.ventas_online.infrastructure.dto.purchase.PurchaseResponse;
import com.proyecto.ventas_online.infrastructure.dto.purchase.SaleResponse;

import java.util.List;
import java.util.UUID;

public class PurchaseApiProxy implements PurchaseApi {

    private final PurchaseApi real;
    private final AccessGuard guard;

    public PurchaseApiProxy(PurchaseApi real, AccessGuard guard) {
        this.real = real;
        this.guard = guard;
    }

    @Override public CheckoutResultResponse checkout(PaymentInput input) { return real.checkout(input); }
    @Override public PurchaseResponse confirm(String transactionId) { return real.confirm(transactionId); }
    @Override public PurchaseResponse cancel(UUID idPurchase) { return real.cancel(idPurchase); }
    @Override public PurchaseResponse findById(UUID idPurchase) { return real.findById(idPurchase); }
    @Override public List<PurchaseResponse> getHistory() { return real.getHistory(); }

    @Override
    public List<SaleResponse> findAll() {
        guard.requireAdmin();
        return real.findAll();
    }
}
