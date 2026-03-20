package com.stefano.order_management_api.model.dto;

import java.util.List;
import java.util.UUID;

public class OrderResponse {
    
    UUID id;

    UUID userId;

    List<Long> productIds;

    public OrderResponse() {
    }

    public OrderResponse(UUID id, List<Long> productIds, UUID userId) {
        this.id = id;
        this.productIds = productIds;
        this.userId = userId;
    }

    public UUID getId() {
        return id;
    }

    public List<Long> getProductIds() {
        return productIds;
    }

    public UUID getUserId() {
        return userId;
    }

}
