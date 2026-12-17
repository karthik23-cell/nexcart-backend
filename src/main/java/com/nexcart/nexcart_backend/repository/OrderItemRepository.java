package com.nexcart.nexcart_backend.repository;

import com.nexcart.nexcart_backend.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}
