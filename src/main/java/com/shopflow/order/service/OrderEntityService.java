package com.shopflow.order.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.shopflow.order.entity.OrderEntity;
import com.shopflow.order.repository.OrderEntityRepository;

@Service
public class OrderEntityService {

    private final OrderEntityRepository repository;

    public OrderEntityService(OrderEntityRepository repository) {
        this.repository = repository;
    }

    public List<OrderEntity> findAll() {
        return repository.findAll();
    }

    public OrderEntity findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("OrderEntity not found: " + id));
    }

    public OrderEntity create(OrderEntity entity) {
        return repository.save(entity);
    }

    public OrderEntity update(Long id, OrderEntity entity) {
        findById(id);
        entity.setId(id);
        return repository.save(entity);
    }

    public void delete(Long id) {
        findById(id);
        repository.deleteById(id);
    }
}
