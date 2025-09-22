package com.demo.productapi.adapters;

import com.demo.productapi.application.services.ProductService;
import com.demo.productapi.domain.ports.ProductRepositoryPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {
    @Bean
    public ProductService productService(ProductRepositoryPort repo) {
        return new ProductService(repo);
    }
}
