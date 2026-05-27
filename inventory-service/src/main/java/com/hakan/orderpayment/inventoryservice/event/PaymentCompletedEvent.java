package com.hakan.orderpayment.inventoryservice.event;
import java.util.UUID;
public record PaymentCompletedEvent(UUID orderId, String userEmail, UUID paymentId) {}
