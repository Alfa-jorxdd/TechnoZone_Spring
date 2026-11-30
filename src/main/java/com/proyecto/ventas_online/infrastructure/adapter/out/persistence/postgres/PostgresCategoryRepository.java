package com.proyecto.ventas_online.infrastructure.adapter.out.persistence.postgres;

import com.proyecto.ventas_online.application.ports.out.CategoryRepositoryPort;
import com.proyecto.ventas_online.domain.model.Category;
import com.proyecto.ventas_online.infrastructure.adapter.out.persistence.postgres.mapper.CategoryJpaMapper;
import com.proyecto.ventas_online.infrastructure.adapter.out.persistence.postgres.repository.CategoryJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
@Profile("postgres")
@RequiredArgsConstructor
public class PostgresCategoryRepository implements CategoryRepositoryPort {

    private final CategoryJpaRepository jpa;
    private final CategoryJpaMapper mapper;

    @Override public Category saveCategory(Category c) {
        return mapper.toDomain(jpa.save(mapper.toEntity(c)));
    }
    @Override public Category updateCategory(Category c) {
        return mapper.toDomain(jpa.save(mapper.toEntity(c)));
    }
    @Override public Optional<Category> findCategoryById(UUID id) {

        return jpa.findById(id).map(mapper::toDomain);
    }
    @Override public List<Category> getAll() {
        return jpa.findAll().stream().map(mapper::toDomain).toList();
    }
    @Override public void deleteCategory(UUID id) {
        jpa.deleteById(id);
    }
}
