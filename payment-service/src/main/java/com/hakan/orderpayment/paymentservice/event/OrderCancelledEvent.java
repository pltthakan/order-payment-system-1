package com.hakan.orderpayment.paymentservice.event;
import java.util.UUID;
public record OrderCancelledEvent(UUID orderId, String userEmail, String reason) {}
