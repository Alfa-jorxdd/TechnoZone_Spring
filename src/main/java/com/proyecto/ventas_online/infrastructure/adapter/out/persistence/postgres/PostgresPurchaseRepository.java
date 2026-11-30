package com.proyecto.ventas_online.infrastructure.adapter.out.persistence.postgres;

import com.proyecto.ventas_online.application.ports.out.PurchaseRepositoryPort;
import com.proyecto.ventas_online.domain.model.Purchase;
import com.proyecto.ventas_online.infrastructure.adapter.out.persistence.postgres.mapper.PurchaseJpaMapper;
import com.proyecto.ventas_online.infrastructure.adapter.out.persistence.postgres.repository.PurchaseJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
@Profile("postgres")
@RequiredArgsConstructor
public class PostgresPurchaseRepository implements PurchaseRepositoryPort {

    private final PurchaseJpaRepository jpa;
    private final PurchaseJpaMapper mapper;

    @Override
    public Purchase save(Purchase purchase) {
        return mapper.toDomain(jpa.save(mapper.toEntity(purchase)));
    }

    @Override
    public Optional<Purchase> findById(UUID idPurchase) {
        return jpa.findById(idPurchase).map(mapper::toDomain);
    }

    @Override
    public Optional<Purchase> findByTransactionId(String transactionId) {
        return jpa.findByTransactionId(transactionId).map(mapper::toDomain);
    }

    @Override
    public List<Purchase> findByClientId(UUID idClient) {
        return jpa.findByIdClientOrderByCreatedAtDesc(idClient).stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public List<Purchase> findAll() {
        return jpa.findAll(Sort.by(Sort.Direction.DESC, "createdAt")).stream()
                .map(mapper::toDomain)
                .toList();
    }
}
