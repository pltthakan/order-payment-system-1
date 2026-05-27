package com.hakan.orderpayment.notificationservice.event;
import java.util.UUID;
public record StockReservedEvent(UUID orderId, String userEmail) {}
