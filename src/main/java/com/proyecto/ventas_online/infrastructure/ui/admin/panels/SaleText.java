package com.proyecto.ventas_online.infrastructure.ui.admin.panels;

import com.proyecto.ventas_online.domain.model.PaymentMethod;
import com.proyecto.ventas_online.domain.model.PaymentStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

final class SaleText {

    private static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private SaleText() {}

    static String status(PaymentStatus status) {
        return switch (status) {
            case COMPLETED -> "Pagada";
            case PENDING_APPROVAL -> "Pendiente";
            case FAILED -> "Fallida";
            case CANCELLED -> "Cancelada";
        };
    }

    static String method(PaymentMethod method) {
        return switch (method) {
            case PAYPAL -> "PayPal";
            case YAPE -> "Yape";
            default -> method.name();
        };
    }

    static String money(BigDecimal value) {
        return String.format("S/ %,.2f", value);
    }

    static String date(LocalDateTime date) {
        return date.format(DATE);
    }
}
