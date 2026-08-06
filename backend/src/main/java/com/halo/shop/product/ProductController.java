package com.halo.shop.product;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductRepository repository;
    public ProductController(ProductRepository repository) { this.repository = repository; }

    @GetMapping
    public List<Product> list(@RequestParam(defaultValue="") String search, @RequestParam(defaultValue="") String category) {
        if (!search.isBlank() && !category.isBlank()) return repository.findByNameContainingIgnoreCaseAndCategoryIgnoreCaseOrderByCreatedAtDesc(search, category);
        if (!search.isBlank()) return repository.findByNameContainingIgnoreCaseOrderByCreatedAtDesc(search);
        if (!category.isBlank()) return repository.findByCategoryIgnoreCaseOrderByCreatedAtDesc(category);
        return repository.findAllByOrderByCreatedAtDesc();
    }
    @GetMapping("/{id}")
    public Product detail(@PathVariable Long id) {
        return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "상품을 찾을 수 없습니다."));
    }
}
