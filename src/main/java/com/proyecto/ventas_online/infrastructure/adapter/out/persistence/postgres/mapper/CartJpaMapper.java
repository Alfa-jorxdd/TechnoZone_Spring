package com.proyecto.ventas_online.infrastructure.adapter.out.persistence.postgres.mapper;

import com.proyecto.ventas_online.domain.model.Cart;
import com.proyecto.ventas_online.domain.model.CartItem;
import com.proyecto.ventas_online.infrastructure.adapter.out.persistence.postgres.entity.CartJpaEntity;
import com.proyecto.ventas_online.infrastructure.adapter.out.persistence.postgres.entity.embeddable.CartItemEmbeddable;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class CartJpaMapper {

    public CartJpaEntity toEntity(Cart cart) {
        CartJpaEntity e = new CartJpaEntity();
        e.setIdCart(cart.getIdCart());
        e.setIdClient(cart.getIdClient());
        e.setItems(cart.getItems().stream()
                .map(this::toEmbeddable)
                .collect(Collectors.toCollection(ArrayList::new)));
        return e;
    }

    public Cart toDomain(CartJpaEntity e) {
        List<CartItem> items = e.getItems().stream()
                .map(i -> new CartItem(i.getIdProduct(), i.getQuantity(), i.getUnitPrice()))
                .collect(Collectors.toCollection(ArrayList::new));
        return Cart.restore(e.getIdCart(), e.getIdClient(), items);
    }

    private CartItemEmbeddable toEmbeddable(CartItem i) {
        CartItemEmbeddable e = new CartItemEmbeddable();
        e.setIdProduct(i.getIdProduct());
        e.setQuantity(i.getQuantity());
        e.setUnitPrice(i.getUnitPrice());
        return e;
    }
}