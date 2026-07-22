package com.ecommerce.checkoutcore.repository;

import com.ecommerce.checkoutcore.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
}