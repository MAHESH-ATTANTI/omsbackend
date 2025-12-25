package com.bookstore.omsbackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.bookstore.omsbackend.entity.OrderEntity;

public interface OrderRepository extends JpaRepository<OrderEntity, Long> {
}
