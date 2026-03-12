package com.ecommerce.products.dto;

import com.ecommerce.products.enums.ProductStatus;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductsDto {
    private UUID id;

    @NotNull(message = "Name can not be a null or empty")
    @Size(min = 5, max = 50, message = "The length of the Product name should be between 5 and 30")
    private String name;

    @Size(max = 150, message = "The length of the Product description should be less than 150")
    private String description;


    @NotNull(message = "Price is mandatory")
    @DecimalMin(value = "0.0", inclusive = false, message = "Price must be greater than 0")
    @Digits(integer = 10, fraction = 2, message = "Price must have up to 10 digits before and 2 after the decimal point")
    private BigDecimal price;

    @NotNull(message = "Stock is mandatory")
    @Min(value = 0, message = "Stock cannot be negative")
    private Integer stock;

    private UUID categoryId;

    @NotNull(message = "Status is mandatory")
    private ProductStatus status;

}
