package com.hakan.orderpayment.inventoryservice.event;
import java.util.UUID;
public record PaymentFailedEvent(UUID orderId, String userEmail, String reason) {}
