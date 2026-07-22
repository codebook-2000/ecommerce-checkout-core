package com.ecommerce.checkoutcore.dto;

public record CheckoutSummary(
        int subtotalInCents,
        int discountInCents,
        int totalInCents
) {}