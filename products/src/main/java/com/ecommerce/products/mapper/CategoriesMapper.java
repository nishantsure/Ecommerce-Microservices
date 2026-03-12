package com.ecommerce.products.mapper;

import com.ecommerce.products.dto.CategoriesDto;
import com.ecommerce.products.entity.Categories;

public class CategoriesMapper {

    private CategoriesMapper() {
        // Utility class
    }

    public static CategoriesDto toDto(Categories entity) {

        if (entity == null) return null;

        CategoriesDto dto = new CategoriesDto();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setStatus(entity.getStatus());

        return dto;
    }

    public static Categories toEntity(CategoriesDto dto) {

        if (dto == null) return null;

        Categories entity = new Categories();
        entity.setId(dto.getId());
        entity.setName(dto.getName());
        entity.setStatus(dto.getStatus());

        return entity;
    }
}
