package com.example.simpleshop.order.infrastructure;

import com.example.simpleshop.common.infrastructure.SpringDataOrderRepository;
import com.example.simpleshop.order.domain.Order;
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

    @Override
    public long count() { return jpaRepo.count(); }
}
