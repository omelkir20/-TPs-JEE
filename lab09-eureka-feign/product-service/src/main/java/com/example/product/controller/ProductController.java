package com.example.product.controller;

import com.example.product.model.Product;
import jakarta.annotation.PostConstruct;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/products")
public class ProductController {
    private Map<Long, Product> productMap = new HashMap<>();

    @PostConstruct
    public void setup() {
        productMap.put(1L, new Product(1L, "Laptop", "High performance laptop", 999.99));
        productMap.put(2L, new Product(2L, "Phone", "Smartphone with great camera", 699.99));
        productMap.put(3L, new Product(3L, "Tablet", "Lightweight tablet", 499.99));
    }

    @GetMapping
    public List<Product> getAllProducts() { return new ArrayList<>(productMap.values()); }

    @GetMapping("/{id}")
    public Product getProduct(@PathVariable Long id) {
        Product p = productMap.get(id);
        if (p == null) throw new RuntimeException("Product not found: " + id);
        return p;
    }

    @PostMapping
    public Product createProduct(@RequestBody Product product) {
        long newId = productMap.size() + 1L;
        product.setId(newId);
        productMap.put(newId, product);
        return product;
    }
}
