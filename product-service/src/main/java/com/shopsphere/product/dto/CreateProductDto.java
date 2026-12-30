package com.shopsphere.product.dto;

import com.shopsphere.common.entity.Money;
import com.shopsphere.product.annotations.ValidPrice;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateProductDto {

    @NotBlank(message = "SKU is required")
    @Size(max = 50, message = "SKU must not be more than 50 characters")
    private String sku;

    @NotBlank(message = "Title is required")
    @Size(max = 200, message = "Title must not be more than 200 characters")
    private String title;

    @Size(max = 2000, message = "Description must not be more than 2000 characters")
    private String description;

    @NotNull(message = "Price is required")
    @ValidPrice
    private Money price;
}
