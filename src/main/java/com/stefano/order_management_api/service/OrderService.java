package com.stefano.order_management_api.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.stefano.order_management_api.model.entity.Order;
import com.stefano.order_management_api.repository.OrderRepository;
import com.stefano.order_management_api.repository.UserRepository;
import com.stefano.order_management_api.model.entity.User;
import com.stefano.order_management_api.model.dto.CreateOrderRequest;
import com.stefano.order_management_api.model.entity.Product;
import com.stefano.order_management_api.repository.ProductRepository;



@Service
public class OrderService {

    private final OrderRepository repository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    public OrderService(OrderRepository repository, UserRepository userRepository,ProductRepository productRepository) {
        this.repository = repository;
        this.userRepository = userRepository;
        this.productRepository = productRepository;
    }

    public Order createOrder(UUID userId,CreateOrderRequest request) {
        User user = userRepository.findById(userId).orElseThrow();

        List<Product> products = productRepository.findAllById(request.getProductIds());

        BigDecimal total = BigDecimal.ZERO;

        for(Product p:products){
            if(p.getStock() <= 0){
                throw new RuntimeException("Product is out of stock: "+p.getName());
            }
            total.add(p.getPrice());
            p.setStock(p.getStock()-1);
        }

        Order order = new Order(user,products,total);

        return repository.save(order);
    }

    public List<Order> getOrdersByemail(String email){
        return repository.findByUserEmail(email);
    }
}
