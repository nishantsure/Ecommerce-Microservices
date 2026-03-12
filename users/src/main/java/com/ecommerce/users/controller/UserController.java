package com.ecommerce.users.controller;


import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping(path="/user",produces = {MediaType.APPLICATION_JSON_VALUE})
public class UserController {

    private static final Logger logger = LoggerFactory.getLogger(UserController.class);

    @GetMapping("hellousers")
    public String hello(@RequestHeader("ecommerce-correlation-id")
                            String correlationId){
        logger.debug("ecommerce-correlation-id found: {} ", correlationId);
        return "hello from users service";
    }
}
