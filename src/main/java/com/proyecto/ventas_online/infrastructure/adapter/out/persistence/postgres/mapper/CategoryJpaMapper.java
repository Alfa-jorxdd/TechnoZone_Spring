package com.proyecto.ventas_online.infrastructure.adapter.out.persistence.postgres.mapper;

import com.proyecto.ventas_online.domain.model.Category;
import com.proyecto.ventas_online.infrastructure.adapter.out.persistence.postgres.entity.CategoryJpaEntity;
import org.springframework.stereotype.Component;

@Component
public class CategoryJpaMapper {
    public CategoryJpaEntity toEntity(Category c) {
        CategoryJpaEntity e = new CategoryJpaEntity();
        e.setId(c.getId());
        e.setName(c.getName());
        return e;
    }

    public Category toDomain(CategoryJpaEntity e) {
        return new Category.CategoryBuild()
                .name(e.getName())
                .id(e.getId())
                .buildExisting();
    }
}