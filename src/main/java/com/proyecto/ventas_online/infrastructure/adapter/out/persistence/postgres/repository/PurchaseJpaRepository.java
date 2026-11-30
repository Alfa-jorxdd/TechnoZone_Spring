package com.proyecto.ventas_online.infrastructure.adapter.out.persistence.postgres.repository;

import com.proyecto.ventas_online.infrastructure.adapter.out.persistence.postgres.entity.PurchaseJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PurchaseJpaRepository extends JpaRepository<PurchaseJpaEntity, UUID> {

    List<PurchaseJpaEntity> findByIdClientOrderByCreatedAtDesc(UUID idClient);

    Optional<PurchaseJpaEntity> findByTransactionId(String transactionId);
}
