package com.nexcart.nexcart_backend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productId;

    private String name;

    private int stock;

    @Enumerated(EnumType.STRING)
    private Category category;

    @Column(precision = 10, scale = 2)
    private BigDecimal price;
}