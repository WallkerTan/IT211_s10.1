package org.example.bt2.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaymentRequest {

    private Long orderId;

    private Long userId;

    private Double amount;
}
