package com.proyecto.ventas_online.infrastructure.adapter.out.persistence.postgres.entity;

import com.proyecto.ventas_online.domain.model.PaymentMethod;
import com.proyecto.ventas_online.domain.model.PaymentStatus;
import com.proyecto.ventas_online.infrastructure.adapter.out.persistence.postgres.entity.embeddable.PurchaseItemEmbeddable;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "purchases", indexes = {
        @Index(name = "idx_purchases_client", columnList = "idClient"),
        @Index(name = "idx_purchases_transaction", columnList = "transactionId")
})
@Getter
@Setter
@NoArgsConstructor
public class PurchaseJpaEntity {

    @Id
    private UUID idPurchase;

    @Column(nullable = false)
    private UUID idClient;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal total;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentMethod paymentMethod;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentStatus status;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    private String transactionId;     // puede ser null (compra que aún no pasó por el gateway)

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "purchase_items", joinColumns = @JoinColumn(name = "purchase_id"))
    private List<PurchaseItemEmbeddable> items = new ArrayList<>();
}
