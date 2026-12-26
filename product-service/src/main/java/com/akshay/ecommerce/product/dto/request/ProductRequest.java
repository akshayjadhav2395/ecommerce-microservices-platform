package com.akshay.ecommerce.product.dto.request;

import jakarta.validation.constraints.*;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class ProductRequest {

    @NotBlank(message = "Product name cannot be blank")
    @Size(max = 100, message = "Product name cannot exceed 100 characters")
    private String name;

    @NotBlank(message = "Product description cannot be blank")
    @Size(max = 500, message = "Product description cannot exceed 500 characters")
    private String description;

    @NotBlank(message = "Product SKU cannot be blank")
    @Size(max = 50, message = "Product SKU cannot exceed 50 characters")
    private String sku;

    @NotNull(message = "Product price cannot be null")
    @DecimalMin(value = "0.0", inclusive = false, message = "Product price must be greater than 0")
    @Digits(integer = 10, fraction = 2, message = "Product price must have at most 2 decimal places")
    private BigDecimal price;

    @Size(max = 100, message = "Product brand cannot exceed 50 characters")
    private String brand;

    @NotBlank(message = "Product category cannot be blank")
    @Size(max = 100, message = "Product category cannot exceed 50 characters")
    private String category;

    private String imageUrl;
}
