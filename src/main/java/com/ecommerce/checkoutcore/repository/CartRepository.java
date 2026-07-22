package com.ecommerce.checkoutcore.repository;

import com.ecommerce.checkoutcore.model.Cart;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CartRepository extends CrudRepository<Cart, Long> {
}