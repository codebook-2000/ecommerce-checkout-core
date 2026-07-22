package com.ecommerce.checkoutcore.service;

import com.ecommerce.checkoutcore.model.Cart;
import com.ecommerce.checkoutcore.model.CartItem;
import com.ecommerce.checkoutcore.model.Product;
import com.ecommerce.checkoutcore.repository.CartRepository;
import com.ecommerce.checkoutcore.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CartService {

    private final CartRepository cartRepository;
    private final ProductRepository productRepository;

    public CartService(CartRepository cartRepository, ProductRepository productRepository) {
        this.cartRepository = cartRepository;
        this.productRepository = productRepository;
    }

    public Cart getCart(Long userId) {
        return cartRepository.findById(userId).orElse(new Cart(userId));
    }

    public Cart modifyCartItem(Long userId, Long productId, int quantity) {
        Cart cart = getCart(userId);

        // Edge Case: If quantity is 0 or less, remove the item entirely
        if (quantity <= 0) {
            cart.getItems().removeIf(item -> item.getProductId().equals(productId));
        } else {
            Optional<CartItem> existingItem = cart.getItems().stream()
                    .filter(item -> item.getProductId().equals(productId))
                    .findFirst();

            if (existingItem.isPresent()) {
                existingItem.get().setQuantity(quantity);
            } else {
                Product product = productRepository.findById(productId)
                        .orElseThrow(() -> new IllegalArgumentException("Product not found"));
                cart.getItems().add(new CartItem(
                        product.getId(),
                        product.getName(),
                        quantity,
                        product.getPriceInCents()
                ));
            }
        }

        // Edge Case: If removing the last item, clear the cart from Redis completely
        if (cart.getItems().isEmpty()) {
            cartRepository.deleteById(userId);
            return new Cart(userId);
        }

        return cartRepository.save(cart);
    }

    public Cart removeCartItem(Long userId, Long productId) {
        return modifyCartItem(userId, productId, 0); // Reusing logic to enforce 0 quantity
    }

    public void clearCart(Long userId) {
        cartRepository.deleteById(userId);
    }
}