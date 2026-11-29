package com.proyecto.ventas_online.application.service.payment.state;

import com.proyecto.ventas_online.application.service.payment.state.context.PurchaseContext;
import com.proyecto.ventas_online.domain.exception.purchase.InvalidPurchaseTransitionException;

abstract class ClosedState implements PurchaseState {

    @Override public void complete(PurchaseContext ctx) { throw invalid("complete"); }
    @Override public void fail(PurchaseContext ctx, String reason) { throw invalid("mark as failed"); }
    @Override public void cancel(PurchaseContext ctx) { throw invalid("cancel"); }

    private InvalidPurchaseTransitionException invalid(String action) {
        return new InvalidPurchaseTransitionException(status(), action);
    }
}