package com.ecommerce.checkoutcore.service;

import com.ecommerce.checkoutcore.dto.CheckoutSummary;
import com.ecommerce.checkoutcore.model.Cart;
import com.ecommerce.checkoutcore.model.CartItem;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CheckoutServiceTest {

    @Mock
    private CartService cartService;

    @InjectMocks
    private CheckoutService checkoutService;

    private Cart mockCart;
    private final Long userId = 1L;

    @BeforeEach
    void setUp() {
        mockCart = new Cart(userId);
        // Cart total: 2 items * $10.00 (1000 cents) = $20.00 (2000 cents)
        mockCart.setItems(List.of(new CartItem(100L, "Test Product", 2, 1000)));
    }

    @Test
    void testCalculateTotal_NoDiscount() {
        when(cartService.getCart(userId)).thenReturn(mockCart);

        CheckoutSummary summary = checkoutService.calculateTotal(userId, null);

        assertEquals(2000, summary.subtotalInCents());
        assertEquals(0, summary.discountInCents());
        assertEquals(2000, summary.totalInCents());
    }

    @Test
    void testCalculateTotal_PercentageDiscount() {
        when(cartService.getCart(userId)).thenReturn(mockCart);

        CheckoutSummary summary = checkoutService.calculateTotal(userId, "SAVE10");

        // 10% of 2000 = 200
        assertEquals(2000, summary.subtotalInCents());
        assertEquals(200, summary.discountInCents());
        assertEquals(1800, summary.totalInCents());
    }

    @Test
    void testCalculateTotal_FlatRateDiscount() {
        when(cartService.getCart(userId)).thenReturn(mockCart);

        CheckoutSummary summary = checkoutService.calculateTotal(userId, "MINUS500");

        // Flat $5.00 (500 cents) off
        assertEquals(2000, summary.subtotalInCents());
        assertEquals(500, summary.discountInCents());
        assertEquals(1500, summary.totalInCents());
    }

    @Test
    void testCalculateTotal_DiscountExceedsSubtotal_DoesNotDropBelowZero() {
        // Change cart to have a total of $3.00 (300 cents)
        mockCart.setItems(List.of(new CartItem(101L, "Cheap Product", 1, 300)));
        when(cartService.getCart(userId)).thenReturn(mockCart);

        // Apply a $5.00 discount
        CheckoutSummary summary = checkoutService.calculateTotal(userId, "MINUS500");

        assertEquals(300, summary.subtotalInCents());
        assertEquals(300, summary.discountInCents()); // Discount should be capped at 300
        assertEquals(0, summary.totalInCents());      // Total must not be negative
    }
}