package com.proyecto.ventas_online.infrastructure.adapter.out.persistence.postgres;

import com.proyecto.ventas_online.application.ports.out.ProductRepositoryPort;
import com.proyecto.ventas_online.domain.model.Product;
import com.proyecto.ventas_online.infrastructure.adapter.out.persistence.postgres.mapper.ProductJpaMapper;
import com.proyecto.ventas_online.infrastructure.adapter.out.persistence.postgres.repository.ProductJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
@Profile("postgres")
@RequiredArgsConstructor
public class PostgresProductRepository implements ProductRepositoryPort {

    private final ProductJpaRepository jpa;
    private final ProductJpaMapper mapper;

    @Override
    public Optional<Product> findProductById(UUID id) {
        return jpa.findById(id).map(mapper::toDomain);
    }

    @Override
    public Product saveProduct(Product productBySave) {
        return mapper.toDomain(jpa.save(mapper.toEntity(productBySave)));
    }

    @Override
    public void deleteProduct(UUID id) {
        jpa.deleteById(id);
    }

    @Override
    public Product updateProduct(Product productByUpdate) {
        return mapper.toDomain(jpa.save(mapper.toEntity(productByUpdate)));
    }

    @Override
    public List<Product> getAll() {
        return jpa.findAll().stream().map(mapper::toDomain).toList();
    }
}
