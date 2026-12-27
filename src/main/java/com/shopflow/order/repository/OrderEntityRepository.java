package com.shopflow.order.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.shopflow.order.entity.OrderEntity;

public interface OrderEntityRepository extends JpaRepository<OrderEntity, Long> {
}
