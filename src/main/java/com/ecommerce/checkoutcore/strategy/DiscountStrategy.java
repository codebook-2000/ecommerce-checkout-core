package com.ecommerce.checkoutcore.strategy;

import com.ecommerce.checkoutcore.model.Cart;

public interface DiscountStrategy {
    /**
     * Calculates the discount amount in cents based on the cart contents and subtotal.
     * @param cart The user's cart
     * @param subtotalInCents The total price of items before discount
     * @return The amount to deduct in cents
     */
    int calculateDiscount(Cart cart, int subtotalInCents);
}