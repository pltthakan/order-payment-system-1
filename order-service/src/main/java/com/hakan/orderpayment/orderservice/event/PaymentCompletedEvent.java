package com.hakan.orderpayment.orderservice.event;
import java.util.UUID;
public record PaymentCompletedEvent(UUID orderId, String userEmail, UUID paymentId) {}
