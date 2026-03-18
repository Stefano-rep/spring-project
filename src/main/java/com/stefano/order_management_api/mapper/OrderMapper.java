package com.stefano.order_management_api.mapper;
import com.stefano.order_management_api.model.dto.OrderResponse;
import com.stefano.order_management_api.model.entity.Order;

public class OrderMapper {

    public static OrderResponse toResponse(Order order) {
        return new OrderResponse(
            order.getId(),
            order.getProduct(),
            order.getPrice(),
            order.getUser().getId()
        );
    }
}
