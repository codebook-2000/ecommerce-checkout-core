package com.ecommerce.checkoutcore.service;

import com.ecommerce.checkoutcore.dto.CheckoutSummary;
import com.ecommerce.checkoutcore.model.Cart;
import com.ecommerce.checkoutcore.strategy.DiscountStrategy;
import com.ecommerce.checkoutcore.strategy.FlatRateDiscountStrategy;
import com.ecommerce.checkoutcore.strategy.PercentageDiscountStrategy;
import org.springframework.stereotype.Service;

@Service
public class CheckoutService {

    private final CartService cartService;

    public CheckoutService(CartService cartService) {
        this.cartService = cartService;
    }

    public CheckoutSummary calculateTotal(Long userId, String couponCode) {
        Cart cart = cartService.getCart(userId);

        // 1. Calculate raw subtotal
        int subtotal = cart.getItems().stream()
                .mapToInt(item -> item.getPriceInCents() * item.getQuantity())
                .sum();

        // 2. Determine applicable discount strategy
        DiscountStrategy strategy = getStrategyForCode(couponCode);

        // 3. Calculate discount amount
        int discountAmount = strategy.calculateDiscount(cart, subtotal);

        // Edge Case: Ensure discount does not exceed the subtotal (no negative final totals)
        discountAmount = Math.min(discountAmount, subtotal);

        int finalTotal = subtotal - discountAmount;

        return new CheckoutSummary(subtotal, discountAmount, finalTotal);
    }

    private DiscountStrategy getStrategyForCode(String code) {
        if (code == null || code.isBlank()) {
            return (cart, subtotal) -> 0; // No discount strategy
        }

        return switch (code.toUpperCase()) {
            case "SAVE10" -> new PercentageDiscountStrategy(0.10); // 10% off
            case "MINUS500" -> new FlatRateDiscountStrategy(500);  // $5.00 off
            default -> (cart, subtotal) -> 0; // Invalid code fallback
        };
    }
}