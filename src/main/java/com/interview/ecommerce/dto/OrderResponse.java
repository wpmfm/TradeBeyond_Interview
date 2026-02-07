package com.interview.ecommerce.dto;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class OrderResponse {
    private Long orderId;
    private String userId;
    private Long productId;
    private Integer orderAmount;
    private BigDecimal totalCost;
}
