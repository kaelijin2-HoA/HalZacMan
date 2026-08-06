package com.halo.shop.product;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    boolean existsByName(String name);
    List<Product> findByNameContainingIgnoreCaseOrderByCreatedAtDesc(String search);
    List<Product> findByCategoryIgnoreCaseOrderByCreatedAtDesc(String category);
    List<Product> findByNameContainingIgnoreCaseAndCategoryIgnoreCaseOrderByCreatedAtDesc(String search, String category);
    List<Product> findAllByOrderByCreatedAtDesc();
}
