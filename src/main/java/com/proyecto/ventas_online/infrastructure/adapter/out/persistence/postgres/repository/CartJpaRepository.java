package com.proyecto.ventas_online.infrastructure.adapter.out.persistence.postgres.repository;

import com.proyecto.ventas_online.infrastructure.adapter.out.persistence.postgres.entity.CartJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface CartJpaRepository extends JpaRepository<CartJpaEntity, UUID> {
    Optional<CartJpaEntity> findByIdClient(UUID idClient);
}
