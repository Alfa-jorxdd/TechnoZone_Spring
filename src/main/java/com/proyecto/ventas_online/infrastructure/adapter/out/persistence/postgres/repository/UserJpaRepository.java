package com.proyecto.ventas_online.infrastructure.adapter.out.persistence.postgres.repository;

import com.proyecto.ventas_online.infrastructure.adapter.out.persistence.postgres.entity.UserJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserJpaRepository extends JpaRepository<UserJpaEntity, UUID> {
    Optional<UserJpaEntity> findByEmail(String email);
}