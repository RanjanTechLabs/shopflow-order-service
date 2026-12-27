package com.shopflow.order.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.shopflow.order.entity.OrderEntity;
import com.shopflow.order.service.OrderEntityService;

@RestController
@RequestMapping("/api/orders")
public class OrderEntityController {

    private final OrderEntityService service;

    public OrderEntityController(OrderEntityService service) {
        this.service = service;
    }

    @GetMapping
    public List<OrderEntity> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public OrderEntity findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OrderEntity create(@RequestBody OrderEntity entity) {
        return service.create(entity);
    }

    @PutMapping("/{id}")
    public OrderEntity update(@PathVariable Long id, @RequestBody OrderEntity entity) {
        return service.update(id, entity);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
