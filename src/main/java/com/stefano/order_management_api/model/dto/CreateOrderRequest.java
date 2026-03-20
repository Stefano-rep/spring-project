package com.stefano.order_management_api.model.dto;

import java.util.List;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CreateOrderRequest {
    
    @NotEmpty(message = "At least one product is required to create an order")
    private List<Long> productIds;
}
