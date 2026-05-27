package com.hakan.orderpayment.paymentservice.event;
import java.util.UUID;
public record StockReservationFailedEvent(UUID orderId, String userEmail, String reason) {}
