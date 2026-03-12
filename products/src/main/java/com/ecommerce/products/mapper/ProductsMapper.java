package com.ecommerce.products.mapper;

import com.ecommerce.products.dto.ProductsDto;
import com.ecommerce.products.entity.Categories;
import com.ecommerce.products.entity.Products;

public class ProductsMapper {

    private ProductsMapper() {
        // Utility class
    }

    public static ProductsDto toDto(Products entity) {

        if (entity == null) return null;

        ProductsDto dto = new ProductsDto();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setDescription(entity.getDescription());
        dto.setPrice(entity.getPrice());
        dto.setStock(entity.getStock());
        dto.setStatus(entity.getStatus());

        if (entity.getCategory() != null) {
            dto.setCategoryId(entity.getCategory().getId());
        }

        return dto;
    }

    public static Products toEntity(ProductsDto dto, Categories category) {

        if (dto == null) return null;

        Products entity = new Products();
        entity.setId(dto.getId());
        entity.setName(dto.getName());
        entity.setDescription(dto.getDescription());
        entity.setPrice(dto.getPrice());
        entity.setStock(dto.getStock());
        entity.setStatus(dto.getStatus());
        entity.setCategory(category);

        return entity;
    }
}
