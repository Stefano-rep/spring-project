package com.stefano.order_management_api.mapper;

import com.stefano.order_management_api.model.dto.ProductResponse;
import com.stefano.order_management_api.model.entity.Product;

public class ProductMapper {
    public static ProductResponse toResponse(Product product){
        ProductResponse response = new ProductResponse();
        response.setId(product.getId());
        response.setName(product.getName());
        response.setPrice(product.getPrice());
        response.setStock(product.getStock());

        return response;
    }
    

}
