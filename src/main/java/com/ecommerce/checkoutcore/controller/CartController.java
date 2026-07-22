package com.ecommerce.checkoutcore.controller;

import com.ecommerce.checkoutcore.model.Cart;
import com.ecommerce.checkoutcore.service.CartService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    private Long getAuthenticatedUserId(HttpServletRequest request) {
        // Extracted securely by JwtAuthenticationFilter
        return (Long) request.getAttribute("userId");
    }

    @GetMapping
    public ResponseEntity<Cart> viewCart(HttpServletRequest request) {
        Long userId = getAuthenticatedUserId(request);
        return ResponseEntity.ok(cartService.getCart(userId));
    }

    @PostMapping("/items/{productId}")
    public ResponseEntity<?> addOrUpdateItem(
            HttpServletRequest request,
            @PathVariable Long productId,
            @RequestParam(defaultValue = "1") int quantity) {

        try {
            Long userId = getAuthenticatedUserId(request);
            Cart updatedCart = cartService.modifyCartItem(userId, productId, quantity);
            return ResponseEntity.ok(updatedCart);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/items/{productId}")
    public ResponseEntity<Cart> removeItem(
            HttpServletRequest request,
            @PathVariable Long productId) {

        Long userId = getAuthenticatedUserId(request);
        return ResponseEntity.ok(cartService.removeCartItem(userId, productId));
    }

    @DeleteMapping
    public ResponseEntity<Void> clearCart(HttpServletRequest request) {
        Long userId = getAuthenticatedUserId(request);
        cartService.clearCart(userId);
        return ResponseEntity.noContent().build();
    }
}