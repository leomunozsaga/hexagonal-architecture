package com.demo.productapi.adapters.outbound.persistence;

import com.demo.productapi.domain.models.Product;
import com.demo.productapi.domain.ports.ProductRepositoryPort;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ProductRepositoryAdapter implements ProductRepositoryPort {
    private final ProductJpaRepository jpa;

    public ProductRepositoryAdapter(ProductJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public Product save(Product product) {
        var saved = jpa.save(ProductPersistenceMapper.toEntity(product));
        return ProductPersistenceMapper.toDomain(saved);
    }

    @Override
    public Product update(Product product) {
        var saved = jpa.save(ProductPersistenceMapper.toEntity(product));
        return ProductPersistenceMapper.toDomain(saved);
    }

    @Override
    public Optional<Product> findById(Long id) {
        return jpa.findById(id).map(ProductPersistenceMapper::toDomain);
    }

    @Override
    public List<Product> findAll() {
        return jpa.findAll().stream().map(ProductPersistenceMapper::toDomain).collect(java.util.stream.Collectors.toList());
    }

    @Override
    public void deleteById(Long id) {
        jpa.deleteById(id);
    }
}
