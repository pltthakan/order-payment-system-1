package com.hakan.orderpayment.notificationservice.event;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
public record OrderCreatedEvent(UUID orderId, String userEmail, List<OrderItemEvent> items, BigDecimal totalAmount) {}
