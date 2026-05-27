package com.hakan.orderpayment.paymentservice.event;
import java.util.UUID;
public record OrderPaidEvent(UUID orderId, String userEmail) {}
