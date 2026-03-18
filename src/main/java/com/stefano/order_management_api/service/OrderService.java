package com.stefano.order_management_api.service;

import org.springframework.stereotype.Service;

import com.stefano.order_management_api.model.entity.Order;
import com.stefano.order_management_api.repository.OrderRepository;
import com.stefano.order_management_api.repository.UserRepository;
import com.stefano.order_management_api.model.entity.User;
import com.stefano.order_management_api.model.dto.CreateOrderRequest;



@Service
public class OrderService {

    private final OrderRepository repository;
    private final UserRepository userRepository;

    public OrderService(OrderRepository repository, UserRepository userRepository) {
        this.repository = repository;
        this.userRepository = userRepository;
    }

    public Order createOrder(CreateOrderRequest request) {
        User user = userRepository.findById(request.getUserId()).orElseThrow();
        Order order = new Order(request.getProduct(), request.getPrice(), user);
        return repository.save(order);
    }
}
