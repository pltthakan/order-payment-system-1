package com.hakan.orderpayment.inventoryservice.event;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
public record OrderCreatedEvent(UUID orderId, String userEmail, List<OrderItemEvent> items, BigDecimal totalAmount) {}
