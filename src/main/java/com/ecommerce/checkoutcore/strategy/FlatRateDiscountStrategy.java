package com.ecommerce.checkoutcore.strategy;

import com.ecommerce.checkoutcore.model.Cart;

public class FlatRateDiscountStrategy implements DiscountStrategy {

    private final int flatRateInCents;

    public FlatRateDiscountStrategy(int flatRateInCents) {
        this.flatRateInCents = flatRateInCents;
    }

    @Override
    public int calculateDiscount(Cart cart, int subtotalInCents) {
        if (subtotalInCents <= 0) return 0;
        return flatRateInCents;
    }
}