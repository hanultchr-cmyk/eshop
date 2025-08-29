package com.example.simpleshop.order.infrastructure;

import com.example.simpleshop.order.domain.Order;
import com.example.simpleshop.product.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository {
    Order save(Order order);
    List<Order> findAll();
    long count();
    // (실제 서비스라면 사용자별 조회 등이 필요하나, 예제에서는 모든 주문 조회)
}