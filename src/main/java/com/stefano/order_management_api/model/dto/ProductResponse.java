package com.stefano.order_management_api.model.dto;

import java.math.BigDecimal;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ProductResponse {
    private Long id;

    private String name;

    private BigDecimal price;

    private int stock;
}
