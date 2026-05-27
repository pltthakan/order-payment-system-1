package com.hakan.orderpayment.paymentservice.event;
import java.util.UUID;
public record StockReservedEvent(UUID orderId, String userEmail) {}
