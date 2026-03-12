package com.ecommerce.products.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.NOT_FOUND)
public class CategoriesNotFoundException extends RuntimeException{

    public CategoriesNotFoundException(String msg){
        super(msg);
    }
}
