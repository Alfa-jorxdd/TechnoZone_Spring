package com.proyecto.ventas_online.infrastructure.adapter.out.persistence.inmemory;

import com.proyecto.ventas_online.application.ports.out.CartRepositoryPort;
import com.proyecto.ventas_online.domain.model.Cart;
import com.proyecto.ventas_online.infrastructure.adapter.out.persistence.inmemory.mappers.CartMapper;
import com.proyecto.ventas_online.infrastructure.adapter.out.persistence.inmemory.model.CartEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
@RequiredArgsConstructor
@Profile("memory")
public class InMemoryCartRepository implements CartRepositoryPort {

    private final CartMapper cartMapper;
    private final Map<UUID, CartEntity> repositoryCart = new HashMap<>();

    @Override
    public Optional<Cart> findCartById(UUID id) {
        return Optional.ofNullable(repositoryCart.get(id))
                .map(cartMapper::toDomain);
    }

    @Override
    public Optional<Cart> findCartByUserId(UUID userId) {
        return repositoryCart.values().stream()
                .filter(cartEntity -> cartEntity.getIdClient().equals(userId))
                .findFirst().map(cartMapper::toDomain);
    }

    @Override
    public List<Cart> findAll() {
        return repositoryCart.values().stream()
                .map(cartMapper::toDomain).toList();
    }

    @Override
    public void deleteCartByUserId(UUID id) {
        repositoryCart.values()
                .removeIf(cartEntity -> cartEntity.getIdClient().equals(id));
    }

    @Override
    public Cart saveCart(Cart cartToSave) {
        CartEntity cartSaved = cartMapper.toEntity(cartToSave);
        repositoryCart.put(cartSaved.getIdCart(), cartSaved);
        return cartToSave;
    }
}
