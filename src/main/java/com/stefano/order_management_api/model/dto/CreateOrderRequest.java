package com.stefano.order_management_api.model.dto;

import java.util.UUID;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CreateOrderRequest {

    @NotBlank(message = "Product is required")  
    private String product;
    
    @Min(value = 0, message = "Price must be non-negative")
    private double price;

    private UUID userId;


}
