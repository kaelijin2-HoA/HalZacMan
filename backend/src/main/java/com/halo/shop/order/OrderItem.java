package com.halo.shop.order;

import javax.persistence.*;
import java.math.BigDecimal;

@Entity @Table(name="order_items")
public class OrderItem {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="order_id") private ShopOrder order;
    @Column(name="product_id", nullable=false) private Long productId;
    @Column(name="product_name", nullable=false) private String productName;
    @Column(nullable=false, precision=12, scale=2) private BigDecimal price;
    @Column(nullable=false) private int quantity;
    protected OrderItem() {}
    public OrderItem(Long productId,String productName,BigDecimal price,int quantity){this.productId=productId;this.productName=productName;this.price=price;this.quantity=quantity;}
    void setOrder(ShopOrder order){this.order=order;}
    public Long getId(){return id;} public Long getProductId(){return productId;} public String getProductName(){return productName;}
    public BigDecimal getPrice(){return price;} public int getQuantity(){return quantity;}
}
