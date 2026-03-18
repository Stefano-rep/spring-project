package com.stefano.order_management_api.model.dto;

import java.util.UUID;

public class OrderResponse {
    UUID id;
    String product;
    double price;
    UUID userId;

    public OrderResponse() {
    }

    public OrderResponse(UUID id, String product, double price, UUID userId) {
        this.id = id;
        this.product = product;
        this.price = price;
        this.userId = userId;
    }

    public UUID getId() {
        return id;
    }

    public String getProduct() {
        return product;
    }

    public double getPrice() {
        return price;
    }

    public UUID getUserId() {
        return userId;
    }

}
