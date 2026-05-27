package com.hakan.orderpayment.notificationservice.event;
import java.util.UUID;
public record PaymentFailedEvent(UUID orderId, String userEmail, String reason) {}
