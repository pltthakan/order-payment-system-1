package com.hakan.orderpayment.inventoryservice.event;
import java.util.UUID;
public record OrderCancelledEvent(UUID orderId, String userEmail, String reason) {}
