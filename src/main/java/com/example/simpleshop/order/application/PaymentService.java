package com.example.simpleshop.order.application;

import com.example.simpleshop.order.domain.Order;

public interface PaymentService {
    /** 주문에 대해 결제를 처리하고 성공 여부를 반환 */
    boolean processPayment(Order order);
}