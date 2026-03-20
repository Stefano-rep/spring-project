package com.stefano.order_management_api.model.entity;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue  
    private UUID id;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToMany
    @JoinTable(
        name= "order_products",
        joinColumns = @JoinColumn(name="order_id"),
        inverseJoinColumns = @JoinColumn(name = "product_id")
    )
    private List<Product> products;

    private BigDecimal totalPrice;

    public Order() {
    }

    public Order( User user) {
        this.user = user;
    }

    public Order(User user,List<Product> products,BigDecimal totalPrice){
        this.user = user;
        this.products = products;
        this.totalPrice = totalPrice;
    }

    public UUID getId() {
        return id;
    }

    public List<Product> getProducts() {
        return this.products;
    }

    public User getUser() {
        return user;
    }
}
