package com.stefano.order_management_api.model.entity;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    private String name;

    private BigDecimal price;

    private int stock;

    public Product(){}

    public Product(String name,BigDecimal price, int stock){
        this.name = name;
        this.price = price;
        this.stock = stock;
    }
    
    public Long getId(){
        return this.id;
    }

    public String getName(){
        return this.name;
    }

    public BigDecimal getPrice(){
        return this.price;
    }

    public int getStock(){
        return this.stock;
    }

    public void restock(int amount){
        this.stock+=amount;
    }

    public void setStock(int amount){
        this.stock = amount;
    }

}
