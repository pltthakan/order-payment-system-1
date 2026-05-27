package com.hakan.orderpayment.inventoryservice.event;
import java.math.BigDecimal;
public record OrderItemEvent(Long productId, Integer quantity, BigDecimal unitPrice) {}
