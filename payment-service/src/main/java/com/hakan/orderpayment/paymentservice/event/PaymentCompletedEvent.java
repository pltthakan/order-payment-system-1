package com.hakan.orderpayment.paymentservice.event;
import java.util.UUID;
public record PaymentCompletedEvent(UUID orderId, String userEmail, UUID paymentId) {}
