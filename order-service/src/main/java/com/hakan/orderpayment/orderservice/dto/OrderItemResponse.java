package com.hakan.orderpayment.orderservice.dto;
import java.math.BigDecimal;
public record OrderItemResponse(Long productId, Integer quantity, BigDecimal unitPrice) {}
