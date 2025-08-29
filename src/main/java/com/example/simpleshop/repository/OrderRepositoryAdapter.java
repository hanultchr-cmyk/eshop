package com.example.simpleshop.repository;

import com.example.simpleshop.domain.Order;
import com.example.simpleshop.domain.OrderRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class OrderRepositoryAdapter implements OrderRepository {
    private final SpringDataOrderRepository jpaRepo;
    public OrderRepositoryAdapter(SpringDataOrderRepository jpaRepo) {
        this.jpaRepo = jpaRepo;
    }

    @Override
    public Order save(Order order) {
        return jpaRepo.save(order);
    }
    @Override
    public List<Order> findAll() {
        return jpaRepo.findAll();
    }
}
