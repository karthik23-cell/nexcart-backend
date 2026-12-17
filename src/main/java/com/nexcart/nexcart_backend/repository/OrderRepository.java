package com.nexcart.nexcart_backend.repository;

import com.nexcart.nexcart_backend.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {

}
