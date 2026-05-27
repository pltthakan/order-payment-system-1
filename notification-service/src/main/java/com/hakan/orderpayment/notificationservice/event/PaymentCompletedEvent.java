package com.hakan.orderpayment.notificationservice.event;
import java.util.UUID;
public record PaymentCompletedEvent(UUID orderId, String userEmail, UUID paymentId) {}
