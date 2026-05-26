package org.example.bt2.controller;

import lombok.RequiredArgsConstructor;
import org.example.bt2.dto.PaymentRequest;
import org.example.bt2.entity.OrderEntity;
import org.example.bt2.service.PaymentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/payment")
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/pay")
    public OrderEntity pay(@RequestBody PaymentRequest request) {
        return paymentService.pay(request);
    }
}
