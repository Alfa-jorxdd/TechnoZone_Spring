package com.proyecto.ventas_online.infrastructure.adapter.out.persistence.postgres.entity;

import com.proyecto.ventas_online.infrastructure.adapter.out.persistence.postgres.entity.embeddable.CartItemEmbeddable;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "carts")
@Getter
@Setter
@NoArgsConstructor
public class CartJpaEntity {
    @Id
    private UUID idCart;

    @Column(name = "id_client", nullable = false, unique = true)   // un carrito por cliente
    private UUID idClient;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "cart_items", joinColumns = @JoinColumn(name = "cart_id"))
    private List<CartItemEmbeddable> items = new ArrayList<>();
}
