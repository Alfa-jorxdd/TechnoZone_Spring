package com.proyecto.ventas_online.infrastructure.adapter.out.persistence.postgres;

import com.proyecto.ventas_online.application.ports.out.CartRepositoryPort;
import com.proyecto.ventas_online.domain.model.Cart;
import com.proyecto.ventas_online.infrastructure.adapter.out.persistence.postgres.mapper.CartJpaMapper;
import com.proyecto.ventas_online.infrastructure.adapter.out.persistence.postgres.repository.CartJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
@Profile("postgres")
@RequiredArgsConstructor
public class PostgresCartRepository implements CartRepositoryPort {

    private final CartJpaRepository jpa;
    private final CartJpaMapper mapper;

    @Override public Optional<Cart> findCartByUserId(UUID idUser) { return jpa.findByIdClient(idUser).map(mapper::toDomain); }
    @Override public Optional<Cart> findCartById(UUID id) { return jpa.findById(id).map(mapper::toDomain); }
    @Override public Cart saveCart(Cart cart) { return mapper.toDomain(jpa.save(mapper.toEntity(cart))); }
    @Override public List<Cart> findAll() { return jpa.findAll().stream().map(mapper::toDomain).toList(); }

    @Override
    public void deleteCartByUserId(UUID idUser) {
        jpa.findByIdClient(idUser).ifPresent(jpa::delete);
    }
}
