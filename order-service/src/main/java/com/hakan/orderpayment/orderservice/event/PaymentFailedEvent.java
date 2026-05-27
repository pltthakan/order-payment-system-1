package com.hakan.orderpayment.orderservice.event;
import java.util.UUID;
public record PaymentFailedEvent(UUID orderId, String userEmail, String reason) {}
