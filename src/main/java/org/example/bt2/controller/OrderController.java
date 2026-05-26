package org.example.bt2.controller;

import lombok.RequiredArgsConstructor;
import org.example.bt2.dto.CreateOrderRequest;
import org.example.bt2.entity.OrderEntity;
import org.example.bt2.service.OrderService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public OrderEntity createOrder(@RequestBody CreateOrderRequest request) {
        return orderService.createOrder(request);
    }
}
