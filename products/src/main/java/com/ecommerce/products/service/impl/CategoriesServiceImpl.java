package com.ecommerce.products.service.impl;

import com.ecommerce.products.dto.CategoriesDto;
import com.ecommerce.products.entity.Categories;
import com.ecommerce.products.entity.Products;
import com.ecommerce.products.mapper.CategoriesMapper;
import com.ecommerce.products.mapper.ProductsMapper;
import com.ecommerce.products.repository.CategoriesRepository;
import com.ecommerce.products.repository.ProductsRepository;
import com.ecommerce.products.service.ICategoriesService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@AllArgsConstructor
public class CategoriesServiceImpl implements ICategoriesService {

    private ProductsRepository productsRepository;
    private CategoriesRepository categoriesRepository;

    @Override
    public void createCategories(CategoriesDto categoriesDto) {

        Categories category = CategoriesMapper.toEntity(categoriesDto);
//        category.setCreatedBy("");

        category.setCreatedAt(LocalDateTime.now());

        categoriesRepository.save(category);

    }
}
