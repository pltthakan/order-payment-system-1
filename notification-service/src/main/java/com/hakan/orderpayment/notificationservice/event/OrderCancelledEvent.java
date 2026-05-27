package com.hakan.orderpayment.notificationservice.event;
import java.util.UUID;
public record OrderCancelledEvent(UUID orderId, String userEmail, String reason) {}
