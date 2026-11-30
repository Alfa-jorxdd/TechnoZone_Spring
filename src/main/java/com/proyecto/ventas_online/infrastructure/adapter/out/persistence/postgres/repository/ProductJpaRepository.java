package com.proyecto.ventas_online.infrastructure.adapter.out.persistence.postgres.repository;

import com.proyecto.ventas_online.infrastructure.adapter.out.persistence.postgres.entity.ProductJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ProductJpaRepository extends JpaRepository<ProductJpaEntity, UUID> { }
