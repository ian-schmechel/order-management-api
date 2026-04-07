package com.ian.ordermanagement.controller;

import com.ian.ordermanagement.dto.OrderRequestDTO;
import com.ian.ordermanagement.dto.OrderResponseDTO;
import com.ian.ordermanagement.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public OrderResponseDTO createOrder(@RequestBody @Valid OrderRequestDTO dto) {
        return orderService.createOrder(dto);
    }
}