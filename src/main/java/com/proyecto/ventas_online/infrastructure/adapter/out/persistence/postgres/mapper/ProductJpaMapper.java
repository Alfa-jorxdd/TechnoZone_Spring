package com.proyecto.ventas_online.infrastructure.adapter.out.persistence.postgres.mapper;

import com.proyecto.ventas_online.domain.model.Product;
import com.proyecto.ventas_online.infrastructure.adapter.out.persistence.postgres.entity.ProductJpaEntity;
import org.springframework.stereotype.Component;

@Component
public class ProductJpaMapper {

    public ProductJpaEntity toEntity(Product product) {
        ProductJpaEntity entity = new ProductJpaEntity();

        entity.setId(product.getId());
        entity.setName(product.getName());
        entity.setDescription(product.getDescription());
        entity.setPrice(product.getPrice());
        entity.setIdCategory(product.getIdCategory());
        entity.setImagePath(product.getImagePath());
        entity.setStock(product.getStock());

        return entity;
    }

    public Product toDomain(ProductJpaEntity entity) {
        return new Product.ProductBuilder()
                .id(entity.getId())
                .name(entity.getName())
                .description(entity.getDescription())
                .price(entity.getPrice())
                .idCategory(entity.getIdCategory())
                .imagePath(entity.getImagePath())
                .stock(entity.getStock())
                .buildExisting();
    }
}
