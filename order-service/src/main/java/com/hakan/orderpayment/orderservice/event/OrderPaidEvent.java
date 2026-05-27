package com.hakan.orderpayment.orderservice.event;
import java.util.UUID;
public record OrderPaidEvent(UUID orderId, String userEmail) {}
