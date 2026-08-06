package com.halo.shop.product;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "products")
public class Product {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false) private String name;
    @Column(nullable = false, length = 2000) private String description;
    @Column(nullable = false, precision = 12, scale = 2) private BigDecimal price;
    @Column(nullable = false) private int stock;
    @Column(nullable = false) private String category;
    @Column(name = "image_url", nullable = false, length = 1000) private String imageUrl;
    @Column(name = "created_at", nullable = false) private LocalDateTime createdAt = LocalDateTime.now();

    protected Product() {}
    public Product(String name, String description, BigDecimal price, int stock, String category, String imageUrl) {
        this.name=name; this.description=description; this.price=price; this.stock=stock; this.category=category; this.imageUrl=imageUrl;
    }
    public void decreaseStock(int quantity) {
        if (quantity < 1 || stock < quantity) throw new IllegalArgumentException("재고가 부족합니다: " + name);
        stock -= quantity;
    }
    public Long getId(){return id;} public String getName(){return name;} public String getDescription(){return description;}
    public BigDecimal getPrice(){return price;} public int getStock(){return stock;} public String getCategory(){return category;}
    public String getImageUrl(){return imageUrl;} public LocalDateTime getCreatedAt(){return createdAt;}
}
