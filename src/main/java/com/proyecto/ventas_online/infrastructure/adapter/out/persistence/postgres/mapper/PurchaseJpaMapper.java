package com.proyecto.ventas_online.infrastructure.adapter.out.persistence.postgres.mapper;

import com.proyecto.ventas_online.domain.model.Purchase;
import com.proyecto.ventas_online.domain.model.PurchaseItem;
import com.proyecto.ventas_online.infrastructure.adapter.out.persistence.postgres.entity.PurchaseJpaEntity;
import com.proyecto.ventas_online.infrastructure.adapter.out.persistence.postgres.entity.embeddable.PurchaseItemEmbeddable;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.stream.Collectors;

@Component
public class PurchaseJpaMapper {

    public PurchaseJpaEntity toEntity(Purchase p) {
        PurchaseJpaEntity e = new PurchaseJpaEntity();
        e.setIdPurchase(p.getIdPurchase());
        e.setIdClient(p.getIdClient());
        e.setTotal(p.getTotal());
        e.setPaymentMethod(p.getPaymentMethod());
        e.setStatus(p.getStatus());
        e.setCreatedAt(p.getCreatedAt());
        e.setTransactionId(p.getTransactionId());
        e.setItems(p.getItems().stream()
                .map(this::toEmbeddable)
                .collect(Collectors.toCollection(ArrayList::new)));   // Hibernate necesita una lista mutable
        return e;
    }

    public Purchase toDomain(PurchaseJpaEntity e) {
        return Purchase.restore(
                e.getIdPurchase(),
                e.getIdClient(),
                e.getItems().stream().map(this::toItem).toList(),
                e.getTotal(),
                e.getPaymentMethod(),
                e.getCreatedAt(),
                e.getStatus(),
                e.getTransactionId());
    }

    private PurchaseItemEmbeddable toEmbeddable(PurchaseItem i) {
        PurchaseItemEmbeddable e = new PurchaseItemEmbeddable();
        e.setIdProduct(i.idProduct());
        e.setProductName(i.productName());
        e.setUnitPrice(i.unitPrice());
        e.setQuantity(i.quantity());
        return e;
    }

    private PurchaseItem toItem(PurchaseItemEmbeddable e) {
        return new PurchaseItem(e.getIdProduct(), e.getProductName(), e.getUnitPrice(), e.getQuantity());
    }
}
