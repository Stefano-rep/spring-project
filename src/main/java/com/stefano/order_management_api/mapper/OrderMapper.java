package com.stefano.order_management_api.mapper;
import com.stefano.order_management_api.model.dto.OrderResponse;
import com.stefano.order_management_api.model.entity.Order;
import com.stefano.order_management_api.model.entity.Product;

public class OrderMapper {
    public static OrderResponse toResponse(Order order) {
        return new OrderResponse(
            order.getId(),
            order.getProducts().stream().map(Product::getId).toList(),
            order.getUser().getId()
        );
    }
}
