package com.demo.productapi.adapters.outbound.persistence;

import com.demo.productapi.adapters.outbound.persistence.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductJpaRepository extends JpaRepository<ProductEntity, Long> { }
