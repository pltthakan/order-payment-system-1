package com.hakan.orderpayment.orderservice.dto;

import com.hakan.orderpayment.orderservice.domain.OrderStatus;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record OrderResponse(UUID id, String userEmail, BigDecimal totalAmount, OrderStatus status, String failureReason, Instant createdAt, List<OrderItemResponse> items) {}
