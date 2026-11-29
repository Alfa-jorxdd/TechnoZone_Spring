package com.proyecto.ventas_online.infrastructure.ui.client.panels.payment;

public interface Payable {
    boolean pay();
    boolean validateFields();
}
