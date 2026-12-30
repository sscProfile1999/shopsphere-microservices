package com.shopsphere.product.repositories;

import com.shopsphere.product.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {

    boolean existsBySellerIdAndSku(Long sellerId, String sku);

    Optional<Product> findByIdAndSellerId(Long id, Long sellerId);
}
