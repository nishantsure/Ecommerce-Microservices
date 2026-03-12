package com.ecommerce.products.controller;

import com.ecommerce.products.constants.ProductsConstants;
import com.ecommerce.products.dto.ProductsDto;
import com.ecommerce.products.dto.ResponseDto;
import com.ecommerce.products.service.IProductsService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping(path="/products",produces = {MediaType.APPLICATION_JSON_VALUE})
@Validated
public class ProductsController {

    private IProductsService iProductsService;

    @PostMapping("createProduct")
    public ResponseEntity<ResponseDto> createProduct(@Valid @RequestBody ProductsDto productsDto){

        iProductsService.createProduct(productsDto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ResponseDto(ProductsConstants.STATUS_201, ProductsConstants.MESSAGE_201));
    }
}
