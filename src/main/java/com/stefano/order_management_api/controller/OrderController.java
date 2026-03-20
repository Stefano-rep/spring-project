package com.stefano.order_management_api.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.stefano.order_management_api.mapper.OrderMapper;
import com.stefano.order_management_api.model.dto.CreateOrderRequest;
import com.stefano.order_management_api.model.dto.OrderResponse;
import com.stefano.order_management_api.model.entity.Order;
import com.stefano.order_management_api.security.CustomUserPrincipal;
import com.stefano.order_management_api.service.OrderService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping(consumes = "application/json")
    public ResponseEntity<OrderResponse> createOrder(@Valid @RequestBody CreateOrderRequest request,@AuthenticationPrincipal CustomUserPrincipal user) {
        Order created = service.createOrder(user.getUserId(),request);
        OrderResponse response = OrderMapper.toResponse(created);
        return ResponseEntity.status(201).body(response);
    }

    @GetMapping
    public ResponseEntity<List<Order>> getOrders(@AuthenticationPrincipal String email){
        return ResponseEntity.ok(service.getOrdersByemail(email));
    }


}
