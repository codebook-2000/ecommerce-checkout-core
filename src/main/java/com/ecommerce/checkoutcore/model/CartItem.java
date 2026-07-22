package com.ecommerce.checkoutcore.model;

import java.io.Serializable;

public class CartItem implements Serializable {
    private Long productId;
    private String name;
    private Integer quantity;
    private Integer priceInCents;

    public CartItem() {}

    public CartItem(Long productId, String name, Integer quantity, Integer priceInCents) {
        this.productId = productId;
        this.name = name;
        this.quantity = quantity;
        this.priceInCents = priceInCents;
    }

    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public Integer getPriceInCents() { return priceInCents; }
    public void setPriceInCents(Integer priceInCents) { this.priceInCents = priceInCents; }
}