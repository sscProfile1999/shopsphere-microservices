package com.shopsphere.product.dto;

import com.shopsphere.common.entity.Money;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ProductDto {

    private Long id;
    private Long sellerId;
    private String sku;
    private String title;
    private String description;
    private Money price;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
