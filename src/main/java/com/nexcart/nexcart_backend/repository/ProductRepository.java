package com.nexcart.nexcart_backend.repository;

import com.nexcart.nexcart_backend.entity.Category;
import com.nexcart.nexcart_backend.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByNameContainingIgnoreCase(String keyword);
    List<Product> findByCategory(Category category);
}
