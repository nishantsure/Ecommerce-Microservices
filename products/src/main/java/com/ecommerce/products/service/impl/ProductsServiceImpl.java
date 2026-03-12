package com.ecommerce.products.service.impl;

import com.ecommerce.products.dto.ProductsDto;
import com.ecommerce.products.entity.Categories;
import com.ecommerce.products.entity.Products;
import com.ecommerce.products.exception.CategoriesNotFoundException;
import com.ecommerce.products.mapper.ProductsMapper;
import com.ecommerce.products.repository.CategoriesRepository;
import com.ecommerce.products.repository.ProductsRepository;
import com.ecommerce.products.service.IProductsService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@AllArgsConstructor
public class ProductsServiceImpl implements IProductsService {

    private ProductsRepository productsRepository;
    private CategoriesRepository categoriesRepository;

    @Override
    public void createProduct(ProductsDto productsDto) {
        Categories category =
                categoriesRepository.findById(productsDto.getCategoryId())
                        .orElseThrow(() -> new CategoriesNotFoundException("Category not found"));
        Products products = ProductsMapper.toEntity(productsDto, category);
        products.setCreatedAt(LocalDateTime.now());
        productsRepository.save(products);
    }




}
