package com.hakan.orderpayment.notificationservice.event;
import java.math.BigDecimal;
public record OrderItemEvent(Long productId, Integer quantity, BigDecimal unitPrice) {}
