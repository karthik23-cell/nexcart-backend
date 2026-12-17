package com.nexcart.nexcart_backend.controller;

import com.nexcart.nexcart_backend.entity.Cart;
import com.nexcart.nexcart_backend.security.CustomUserDetails;
import com.nexcart.nexcart_backend.service.CartService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
public class CartController {
    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }


    @PostMapping("/add")
    public String addToCart(
            @RequestParam Long productId,
            @AuthenticationPrincipal CustomUserDetails userDetails) {

        cartService.addToCart(userDetails.getUserId(), productId);

        return "Product added to cart successfully";
    }

    @GetMapping("/view")
    public List<Cart> getUserCart(
            @AuthenticationPrincipal CustomUserDetails userDetails) {

        return cartService.getUserCart(userDetails.getUserId());
    }

    @PutMapping("/update")
    public String updateCartQuantity(
            @RequestParam Long cartId,
            @RequestParam Integer quantity,
            @AuthenticationPrincipal CustomUserDetails userDetails) {

        cartService.updateCartQuantity(
                cartId,
                userDetails.getUserId(),
                quantity
        );

        return "Cart quantity updated successfully";
    }

    @DeleteMapping("/remove")
    public String removeFromCart(
            @RequestParam Long cartId,
            @AuthenticationPrincipal CustomUserDetails userDetails) {

        cartService.removeFromCart(cartId, userDetails.getUserId());

        return "Product removed from cart successfully";
    }

    @DeleteMapping("/clear")
    public String clearCart(@AuthenticationPrincipal CustomUserDetails userDetails) {
        cartService.clearCart(userDetails.getUserId());
        return "Cart cleared successfully";
    }
    }
