package com.halo.shop.order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.EntityGraph;
import java.util.Optional;
public interface OrderRepository extends JpaRepository<ShopOrder,Long>{
    @EntityGraph(attributePaths = "items")
    Optional<ShopOrder> findByOrderNumber(String orderNumber);
}
