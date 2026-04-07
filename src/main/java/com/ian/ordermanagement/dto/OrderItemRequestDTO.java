package com.ian.ordermanagement.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class OrderItemRequestDTO {

    @NotNull(message = "productId é obrigatório")
    private Long productId;

    @NotNull(message = "quantity é obrigatório")
    @Min(value = 1, message = "Quantidade deve ser maior que 0")
    private Integer quantity;

    public Long getProductId() {
        return productId;
    }

    public Integer getQuantity() {
        return quantity;
    }
}