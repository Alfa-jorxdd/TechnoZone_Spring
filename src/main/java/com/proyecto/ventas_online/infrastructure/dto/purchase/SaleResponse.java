package com.proyecto.ventas_online.infrastructure.dto.purchase;

import java.util.UUID;

public record SaleResponse(UUID idClient, PurchaseResponse purchase) {}
