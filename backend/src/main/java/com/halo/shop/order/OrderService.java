package com.halo.shop.order;

import com.halo.shop.product.Product;
import com.halo.shop.product.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;

@Service
public class OrderService {
    private final OrderRepository orders; private final ProductRepository products;
    public OrderService(OrderRepository orders, ProductRepository products){this.orders=orders;this.products=products;}
    @Transactional
    public ShopOrder create(OrderRequest request){
        ShopOrder order=new ShopOrder("HALO-"+UUID.randomUUID().toString().substring(0,8).toUpperCase(),request.customerName,request.email,request.address);
        for(OrderRequest.Item line:request.items){
            Product product=products.findById(line.productId).orElseThrow(()->new IllegalArgumentException("존재하지 않는 상품입니다."));
            product.decreaseStock(line.quantity);
            order.addItem(new OrderItem(product.getId(),product.getName(),product.getPrice(),line.quantity));
        }
        return orders.save(order);
    }
    @Transactional(readOnly=true)
    public ShopOrder find(String number){return orders.findByOrderNumber(number).orElseThrow(()->new IllegalArgumentException("주문을 찾을 수 없습니다."));}
}
