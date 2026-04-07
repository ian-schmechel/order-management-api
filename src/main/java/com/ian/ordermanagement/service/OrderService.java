package com.ian.ordermanagement.service;

import com.ian.ordermanagement.dto.OrderItemRequestDTO;
import com.ian.ordermanagement.dto.OrderItemResponseDTO;
import com.ian.ordermanagement.dto.OrderRequestDTO;
import com.ian.ordermanagement.dto.OrderResponseDTO;
import com.ian.ordermanagement.entity.Order;
import com.ian.ordermanagement.entity.OrderItem;
import com.ian.ordermanagement.entity.OrderStatus;
import com.ian.ordermanagement.entity.Product;
import com.ian.ordermanagement.entity.User;
import com.ian.ordermanagement.exception.InsufficientStockException;
import com.ian.ordermanagement.exception.ProductNotFoundException;
import com.ian.ordermanagement.repository.OrderRepository;
import com.ian.ordermanagement.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final UserService userService;

    public OrderService(OrderRepository orderRepository,
                        ProductRepository productRepository,
                        UserService userService) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
        this.userService = userService;
    }

    public OrderResponseDTO createOrder(OrderRequestDTO dto) {

        User user = userService.getLoggedUser();

        Order order = new Order();
        order.setStatus(OrderStatus.CREATED);
        order.setCreatedAt(LocalDateTime.now());
        order.setUser(user);

        List<OrderItem> items = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;

        for (OrderItemRequestDTO itemDTO : dto.getItems()) {

            Product product = productRepository.findById(itemDTO.getProductId())
                    .orElseThrow(() -> new ProductNotFoundException("Produto não encontrado"));

            if (product.getStock() < itemDTO.getQuantity()) {
                throw new InsufficientStockException("Estoque insuficiente para o produto: " + product.getName());
            }

            BigDecimal unitPrice = product.getPrice();
            BigDecimal subtotal = unitPrice.multiply(BigDecimal.valueOf(itemDTO.getQuantity()));

            OrderItem item = new OrderItem();
            item.setProduct(product);
            item.setQuantity(itemDTO.getQuantity());
            item.setUnitPrice(unitPrice);
            item.setSubtotal(subtotal);
            item.setOrder(order);

            items.add(item);
            total = total.add(subtotal);

            product.setStock(product.getStock() - itemDTO.getQuantity());
        }

        order.setItems(items);
        order.setTotalAmount(total);

        Order savedOrder = orderRepository.save(order);

        return toResponseDTO(savedOrder);
    }

    private OrderResponseDTO toResponseDTO(Order order) {
        List<OrderItemResponseDTO> items = order.getItems().stream()
                .map(item -> new OrderItemResponseDTO(
                        item.getProduct().getId(),
                        item.getProduct().getName(),
                        item.getQuantity(),
                        item.getUnitPrice(),
                        item.getSubtotal()
                ))
                .toList();

        return new OrderResponseDTO(
                order.getId(),
                order.getStatus(),
                order.getTotalAmount(),
                order.getCreatedAt(),
                items
        );
    }
}