package com.stefano.order_management_api.service;

import org.springframework.stereotype.Service;

import com.stefano.order_management_api.model.dto.CreateProductRequest;
import com.stefano.order_management_api.model.entity.Product;
import com.stefano.order_management_api.repository.ProductRepository;


@Service
public class ProductService {
    private final ProductRepository repository;

    public ProductService(ProductRepository repository){
        this.repository = repository;
    }

    public Product createProduct(CreateProductRequest request){
        Product product = new Product(request.getName(),request.getPrice(),request.getStock());
        return repository.save(product);
    }

    public void restockProduct(Long productId,int amount){
        Product product = repository.findById(productId).orElseThrow();
        product.restock(amount);
        repository.save(product);
    }

    public Product getProductById(Long id){
        return repository.findById(id).orElseThrow();
    }
}
