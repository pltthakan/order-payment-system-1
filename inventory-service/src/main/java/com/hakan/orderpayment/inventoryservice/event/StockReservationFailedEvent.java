package com.hakan.orderpayment.inventoryservice.event;
import java.util.UUID;
public record StockReservationFailedEvent(UUID orderId, String userEmail, String reason) {}
