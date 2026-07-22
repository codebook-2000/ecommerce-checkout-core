package com.ecommerce.checkoutcore.strategy;

import com.ecommerce.checkoutcore.model.Cart;

public class PercentageDiscountStrategy implements DiscountStrategy {

    private final double percentage; // e.g., 0.10 for 10%

    public PercentageDiscountStrategy(double percentage) {
        this.percentage = percentage;
    }

    @Override
    public int calculateDiscount(Cart cart, int subtotalInCents) {
        if (subtotalInCents <= 0) return 0;
        return (int) (subtotalInCents * percentage);
    }
}