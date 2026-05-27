package com.hakan.orderpayment.orderservice.event;
import java.util.UUID;
public record OrderCancelledEvent(UUID orderId, String userEmail, String reason) {}
