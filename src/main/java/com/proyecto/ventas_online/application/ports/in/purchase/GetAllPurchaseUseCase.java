package com.proyecto.ventas_online.application.ports.in.purchase;

import com.proyecto.ventas_online.domain.model.Purchase;

import java.util.List;

public interface GetAllPurchaseUseCase {
    List<Purchase> getAll();
}
