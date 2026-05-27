package com.hakan.orderpayment.inventoryservice.event;
import java.util.UUID;
public record NotificationRequestedEvent(UUID orderId, String userEmail, String type, String message) {}
