package com.ecommerce.products.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoriesDto {
    private UUID id;

    @NotNull(message = "Name can not be a null or empty")
    @Size(min = 5, max = 50, message = "The length of the Category name should be between 5 and 30")
    private String name;


    private Boolean status;
}
