package com.proyecto.ventas_online.infrastructure.adapter.out.persistence.postgres;

import com.proyecto.ventas_online.application.ports.out.UserRepositoryPort;
import com.proyecto.ventas_online.domain.model.User;
import com.proyecto.ventas_online.infrastructure.adapter.out.persistence.postgres.mapper.UserJpaMapper;
import com.proyecto.ventas_online.infrastructure.adapter.out.persistence.postgres.repository.UserJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
@Profile("postgres")
@RequiredArgsConstructor
public class PostgresUserRepository implements UserRepositoryPort {

    private final UserJpaRepository jpa;
    private final UserJpaMapper mapper;

    @Override public User saveUser(User u) {
        return mapper.toDomain(jpa.save(mapper.toEntity(u)));
    }
    @Override public User updateUser(User u) {
        return mapper.toDomain(jpa.save(mapper.toEntity(u)));
    }
    @Override public Optional<User> findUserById(UUID id) {
        return jpa.findById(id).map(mapper::toDomain);
    }
    @Override public Optional<User> findUserByEmail(String email) {
        return jpa.findByEmail(email).map(mapper::toDomain);
    }
    @Override public List<User> getAll() {
        return jpa.findAll().stream().map(mapper::toDomain).toList();
    }
    @Override public void deleteUser(UUID id) {
        jpa.deleteById(id);
    }
}