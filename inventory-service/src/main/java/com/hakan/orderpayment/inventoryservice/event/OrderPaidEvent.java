package com.hakan.orderpayment.inventoryservice.event;
import java.util.UUID;
public record OrderPaidEvent(UUID orderId, String userEmail) {}
