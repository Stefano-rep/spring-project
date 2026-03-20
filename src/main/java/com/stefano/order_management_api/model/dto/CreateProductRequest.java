package com.stefano.order_management_api.model.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CreateProductRequest {

    @NotBlank(message="name is required")
    private String name;

    @Positive
    private BigDecimal price;

    @Positive
    private int stock;
}
