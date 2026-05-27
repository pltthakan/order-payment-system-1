package com.hakan.orderpayment.orderservice.event;
import java.util.UUID;
public record StockReservationFailedEvent(UUID orderId, String userEmail, String reason) {}
