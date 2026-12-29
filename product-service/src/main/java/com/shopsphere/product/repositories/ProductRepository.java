package com.shopsphere.product.repositories;

import com.shopsphere.product.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {

    boolean existsBySellerIdAndSku(Long sellerId, String sku);
}
