package com.hakan.orderpayment.notificationservice.event;
import java.util.UUID;
public record StockReservationFailedEvent(UUID orderId, String userEmail, String reason) {}
