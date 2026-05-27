package com.hakan.orderpayment.orderservice.event;
import java.util.UUID;
public record StockReservedEvent(UUID orderId, String userEmail) {}
