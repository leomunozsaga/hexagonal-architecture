package com.demo.productapi.application.services;

import com.demo.productapi.domain.models.Product;
import com.demo.productapi.domain.ports.ProductRepositoryPort;

import java.util.List;
import java.util.Optional;

public class ProductService {
    private final ProductRepositoryPort repository;

    public ProductService(ProductRepositoryPort repository) {
        this.repository = repository;
    }

    public Product create(Product product) {
        product.setId(null);
        return repository.save(product);
    }

    public Product update(Long id, Product product) {
        product.setId(id);
        return repository.update(product);
    }

    public Optional<Product> get(Long id) {
        return repository.findById(id);
    }

    public List<Product> list() {
        return repository.findAll();
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
