package com.ecommerce.cart.controller;


import lombok.AllArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping(path="/user",produces = {MediaType.APPLICATION_JSON_VALUE})
public class CartController {

    @GetMapping("hello")
    public String hello(){

        return "hello";
    }
}
