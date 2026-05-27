package com.hakan.orderpayment.paymentservice.event;
import java.util.UUID;
public record NotificationRequestedEvent(UUID orderId, String userEmail, String type, String message) {}
