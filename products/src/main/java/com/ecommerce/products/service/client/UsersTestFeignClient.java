package com.ecommerce.products.service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(name = "users")
public interface UsersTestFeignClient {


    @GetMapping("user/hellousers")
    public String hello(@RequestHeader("ecommerce-correlation-id")
                            String correlationId);
}
