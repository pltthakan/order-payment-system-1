package com.hakan.orderpayment.inventoryservice.event;
import java.util.UUID;
public record StockReservedEvent(UUID orderId, String userEmail) {}
