package com.ecommerce.checkoutcore.service;

import com.ecommerce.checkoutcore.model.Cart;
import com.ecommerce.checkoutcore.model.CartItem;
import com.ecommerce.checkoutcore.model.Product;
import com.ecommerce.checkoutcore.repository.CartRepository;
import com.ecommerce.checkoutcore.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CartServiceTest {

    @Mock
    private CartRepository cartRepository;

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private CartService cartService;

    private Cart existingCart;
    private final Long userId = 1L;
    private final Long productId = 100L;

    @BeforeEach
    void setUp() {
        existingCart = new Cart(userId);
        existingCart.getItems().add(new CartItem(productId, "Test Product", 2, 1000));
    }

    @Test
    void testModifyCartItem_QuantityZero_RemovesItemAndClearsCart() {
        when(cartRepository.findById(userId)).thenReturn(Optional.of(existingCart));

        Cart updatedCart = cartService.modifyCartItem(userId, productId, 0);

        // Assert the item is removed
        assertTrue(updatedCart.getItems().isEmpty());

        // Assert the repository delete method was called because the cart is now empty
        verify(cartRepository, times(1)).deleteById(userId);
    }

    @Test
    void testModifyCartItem_AddNewItem_SavesCart() {
        Long newProductId = 200L;
        Product newProduct = new Product("New Product", "Desc", 500);
        newProduct.setId(newProductId);

        when(cartRepository.findById(userId)).thenReturn(Optional.of(existingCart));
        when(productRepository.findById(newProductId)).thenReturn(Optional.of(newProduct));
        when(cartRepository.save(any(Cart.class))).thenReturn(existingCart);

        Cart updatedCart = cartService.modifyCartItem(userId, newProductId, 1);

        assertEquals(2, updatedCart.getItems().size());
        verify(cartRepository, times(1)).save(existingCart);
    }
}