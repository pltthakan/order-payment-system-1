package com.hakan.orderpayment.notificationservice.event;
import java.util.UUID;
public record NotificationRequestedEvent(UUID orderId, String userEmail, String type, String message) {}
