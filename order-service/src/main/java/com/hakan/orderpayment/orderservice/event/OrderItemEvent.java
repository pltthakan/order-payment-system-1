package com.hakan.orderpayment.orderservice.event;
import java.math.BigDecimal;
public record OrderItemEvent(Long productId, Integer quantity, BigDecimal unitPrice) {}
