package com.demo.productapi.adapters.outbound.persistence;

import com.demo.productapi.adapters.outbound.persistence.entity.ProductEntity;
import com.demo.productapi.domain.models.Product;

final class ProductPersistenceMapper {
    private ProductPersistenceMapper() { }

    static ProductEntity toEntity(Product p) {
        ProductEntity e = new ProductEntity();
        e.setId(p.getId());
        e.setName(p.getName());
        e.setPrice(p.getPrice());
        return e;
    }

    static Product toDomain(ProductEntity e) {
        return new Product(e.getId(), e.getName(), e.getPrice());
    }
}
