package com.demo.productapi.adapters.inbound;

import com.demo.productapi.application.services.ProductService;
import com.demo.productapi.domain.models.Product;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {
    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    public static class ProductRequest {
        @NotBlank public String name;
        @NotNull public Long price;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Product create(@Valid @RequestBody ProductRequest req) {
        return service.create(new Product(null, req.name, req.price));
    }

    @PutMapping("/{id}")
    public Product update(@PathVariable Long id, @Valid @RequestBody ProductRequest req) {
        return service.update(id, new Product(id, req.name, req.price));
    }

    @GetMapping("/{id}")
    public Product get(@PathVariable Long id) {
        return service.get(id).orElse(null);
    }

    @GetMapping
    public List<Product> list() {
        return service.list();
    }

    @DeleteMapping("/<built-in function id>")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
