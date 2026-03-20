package com.stefano.order_management_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.stefano.order_management_api.model.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long>{
}
