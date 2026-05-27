package com.hakan.orderpayment.notificationservice.event;
import java.util.UUID;
public record OrderPaidEvent(UUID orderId, String userEmail) {}
