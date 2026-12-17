package com.nexcart.nexcart_backend.repository;

import com.nexcart.nexcart_backend.entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {
Cart findByUser_IdAndProduct_ProductId(Long userId, Long productId);
    List<Cart> findByUser_Id(Long userId);
    Optional<Cart> findByCartIdAndUser_Id(Long cartId, Long userId);
    void deleteByCartIdAndUser_Id(Long cartId, Long userId);
    void deleteByUser_Id(Long userId);
}
