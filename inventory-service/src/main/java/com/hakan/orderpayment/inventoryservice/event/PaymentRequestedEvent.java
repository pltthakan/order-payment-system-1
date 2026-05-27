package com.hakan.orderpayment.inventoryservice.event;
import java.math.BigDecimal;
import java.util.UUID;
public record PaymentRequestedEvent(UUID orderId, String userEmail, BigDecimal amount) {}
