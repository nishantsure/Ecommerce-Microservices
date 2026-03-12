package com.ecommerce.products.controller;


import com.ecommerce.products.constants.CategoriesConstants;
import com.ecommerce.products.constants.ProductsConstants;
import com.ecommerce.products.dto.CategoriesDto;
import com.ecommerce.products.dto.ProductsInfoDto;
import com.ecommerce.products.dto.ResponseDto;
import com.ecommerce.products.service.ICategoriesService;
import com.ecommerce.products.service.client.UsersTestFeignClient;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Value;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController

@RequestMapping(path="/categories",produces = {MediaType.APPLICATION_JSON_VALUE})
@Validated
@AllArgsConstructor
public class CategoriesController {

    private static final Logger logger = LoggerFactory.getLogger(CategoriesController.class);

    private ICategoriesService iCategoriesService;
    private UsersTestFeignClient usersTestFeignClient;

//    public CategoriesController(ICategoriesService iCategoriesService){
//        this.iCategoriesService = iCategoriesService;
//    }

    @Autowired
    private ProductsInfoDto productsInfoDto;


    @PostMapping("createCategories")
    public ResponseEntity<ResponseDto> createCategories(@Valid @RequestBody CategoriesDto categoriesDto){
        iCategoriesService.createCategories(categoriesDto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ResponseDto(CategoriesConstants.STATUS_201, CategoriesConstants.MESSAGE_201));
    }


    @GetMapping("hello")
    public String hello(){

        return "hello";
    }

    @GetMapping("/contact-info")
    public ResponseEntity<ProductsInfoDto> getContactInfo() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(productsInfoDto);
    }

    @GetMapping("/fetchUserDetails")
    public String fetchCustomerDetails(@RequestHeader("ecommerce-correlation-id")
                                           String correlationId){
        logger.debug("ecommerce-correlation-id found: {} ", correlationId);
        return usersTestFeignClient.hello(correlationId);

    }
}
