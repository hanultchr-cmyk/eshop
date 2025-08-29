package com.example.simpleshop.order.domain;

import com.example.simpleshop.product.domain.Product;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Entity
@Table(name = "orderitems")
public class OrderItem {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id")
    private Order order;          // 어떤 주문에 속한 항목인지 (부모 주문)
    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;      // 주문한 상품 (상품 엔티티 참조)
    private int quantity;         // 수량
    private BigDecimal price;     // 주문 당시 상품 단가

    // getters/setters ...

    public OrderItem() {}
    public OrderItem(Product product, int quantity, BigDecimal price) {
        this.product = product;
        this.quantity = quantity;
        this.price = price;
    }
    // ... (toString 등 필요시)
}