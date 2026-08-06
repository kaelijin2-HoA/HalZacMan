package com.halo.shop.order;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity @Table(name="orders")
public class ShopOrder {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(name="order_number", nullable=false, unique=true) private String orderNumber;
    @Column(name="customer_name", nullable=false) private String customerName;
    @Column(nullable=false) private String email;
    @Column(nullable=false, length=1000) private String address;
    @Enumerated(EnumType.STRING) @Column(nullable=false) private OrderStatus status;
    @Column(name="total_amount", nullable=false, precision=12, scale=2) private BigDecimal totalAmount;
    @Column(name="created_at", nullable=false) private LocalDateTime createdAt = LocalDateTime.now();
    @OneToMany(mappedBy="order", cascade=CascadeType.ALL, orphanRemoval=true) private List<OrderItem> items = new ArrayList<>();
    protected ShopOrder() {}
    public ShopOrder(String orderNumber,String customerName,String email,String address){this.orderNumber=orderNumber;this.customerName=customerName;this.email=email;this.address=address;this.status=OrderStatus.PAID;this.totalAmount=BigDecimal.ZERO;}
    public void addItem(OrderItem item){items.add(item);item.setOrder(this);totalAmount=totalAmount.add(item.getPrice().multiply(BigDecimal.valueOf(item.getQuantity())));}
    public Long getId(){return id;} public String getOrderNumber(){return orderNumber;} public String getCustomerName(){return customerName;}
    public String getEmail(){return email;} public String getAddress(){return address;} public OrderStatus getStatus(){return status;}
    public BigDecimal getTotalAmount(){return totalAmount;} public LocalDateTime getCreatedAt(){return createdAt;} public List<OrderItem> getItems(){return items;}
}
