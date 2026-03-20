package com.stefano.order_management_api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.stefano.order_management_api.mapper.ProductMapper;
import com.stefano.order_management_api.model.dto.CreateProductRequest;
import com.stefano.order_management_api.model.dto.ProductResponse;
import com.stefano.order_management_api.model.entity.Product;
import com.stefano.order_management_api.service.ProductService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController
@RequestMapping("products")
public class ProductController {
    private final ProductService service;

    public ProductController(ProductService service){
        this.service = service;
    }

    @PostMapping()
    public ResponseEntity<ProductResponse> createProduct(@RequestBody CreateProductRequest request){
        Product created = service.createProduct(request);
        return ResponseEntity.ok(ProductMapper.toResponse(created));
    }
}
