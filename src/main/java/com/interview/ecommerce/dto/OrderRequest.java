package com.interview.ecommerce.dto;

import lombok.Data;

@Data
public class OrderRequest {
    private String userId;
    private Long productId;
    private Integer orderAmount;
}
