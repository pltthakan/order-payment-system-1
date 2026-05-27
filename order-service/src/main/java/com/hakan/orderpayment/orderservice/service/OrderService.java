package com.hakan.orderpayment.orderservice.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hakan.orderpayment.orderservice.domain.*;
import com.hakan.orderpayment.orderservice.dto.*;
import com.hakan.orderpayment.orderservice.event.*;
import com.hakan.orderpayment.orderservice.repository.OrderRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
public class OrderService {
    private static final Logger log = LoggerFactory.getLogger(OrderService.class);
    private final OrderRepository repository;
    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final ObjectMapper objectMapper;

    public OrderService(OrderRepository repository, KafkaTemplate<String, Object> kafkaTemplate, ObjectMapper objectMapper) {
        this.repository = repository;
        this.kafkaTemplate = kafkaTemplate;
        this.objectMapper = objectMapper;
    }

    @Transactional
    public OrderResponse create(CreateOrderRequest request) {
        OrderEntity order = new OrderEntity();
        order.setId(UUID.randomUUID());
        order.setUserEmail(request.userEmail());
        order.setStatus(OrderStatus.CREATED);
        BigDecimal total = BigDecimal.ZERO;
        for (CreateOrderItemRequest itemRequest : request.items()) {
            OrderItemEntity item = new OrderItemEntity();
            item.setProductId(itemRequest.productId());
            item.setQuantity(itemRequest.quantity());
            item.setUnitPrice(itemRequest.unitPrice());
            order.addItem(item);
            total = total.add(itemRequest.unitPrice().multiply(BigDecimal.valueOf(itemRequest.quantity())));
        }
        order.setTotalAmount(total);
        OrderEntity saved = repository.save(order);
        OrderCreatedEvent event = new OrderCreatedEvent(saved.getId(), saved.getUserEmail(), toItemEvents(saved), saved.getTotalAmount());
        kafkaTemplate.send(Topics.ORDER_CREATED, saved.getId().toString(), event);
        return toResponse(saved);
    }

    @Transactional(readOnly = true)
    public OrderResponse get(UUID id) { return repository.findById(id).map(this::toResponse).orElseThrow(() -> new IllegalArgumentException("Order not found: " + id)); }

    @Transactional(readOnly = true)
    public List<OrderResponse> findByUser(String email) { return repository.findByUserEmailOrderByCreatedAtDesc(email).stream().map(this::toResponse).toList(); }

    @KafkaListener(topics = Topics.STOCK_RESERVED)
    @Transactional
    public void onStockReserved(String payload) throws Exception {
        StockReservedEvent event = objectMapper.readValue(payload, StockReservedEvent.class);
        OrderEntity order = find(event.orderId());
        order.setStatus(OrderStatus.PAYMENT_PENDING);
        repository.save(order);
        kafkaTemplate.send(Topics.PAYMENT_REQUESTED, order.getId().toString(), new PaymentRequestedEvent(order.getId(), order.getUserEmail(), order.getTotalAmount()));
        log.info("Order {} moved to PAYMENT_PENDING", order.getId());
    }

    @KafkaListener(topics = Topics.STOCK_RESERVATION_FAILED)
    @Transactional
    public void onStockReservationFailed(String payload) throws Exception {
        StockReservationFailedEvent event = objectMapper.readValue(payload, StockReservationFailedEvent.class);
        OrderEntity order = find(event.orderId());
        order.setStatus(OrderStatus.CANCELLED);
        order.setFailureReason(event.reason());
        repository.save(order);
        publishCancellation(order, event.reason());
    }

    @KafkaListener(topics = Topics.PAYMENT_COMPLETED)
    @Transactional
    public void onPaymentCompleted(String payload) throws Exception {
        PaymentCompletedEvent event = objectMapper.readValue(payload, PaymentCompletedEvent.class);
        OrderEntity order = find(event.orderId());
        order.setStatus(OrderStatus.PAID);
        repository.save(order);
        kafkaTemplate.send(Topics.ORDER_PAID, order.getId().toString(), new OrderPaidEvent(order.getId(), order.getUserEmail()));
        kafkaTemplate.send(Topics.NOTIFICATION_REQUESTED, order.getId().toString(), new NotificationRequestedEvent(order.getId(), order.getUserEmail(), "ORDER_PAID", "Your order has been paid successfully."));
    }

    @KafkaListener(topics = Topics.PAYMENT_FAILED)
    @Transactional
    public void onPaymentFailed(String payload) throws Exception {
        PaymentFailedEvent event = objectMapper.readValue(payload, PaymentFailedEvent.class);
        OrderEntity order = find(event.orderId());
        order.setStatus(OrderStatus.CANCELLED);
        order.setFailureReason(event.reason());
        repository.save(order);
        publishCancellation(order, event.reason());
    }

    private void publishCancellation(OrderEntity order, String reason) {
        kafkaTemplate.send(Topics.ORDER_CANCELLED, order.getId().toString(), new OrderCancelledEvent(order.getId(), order.getUserEmail(), reason));
        kafkaTemplate.send(Topics.NOTIFICATION_REQUESTED, order.getId().toString(), new NotificationRequestedEvent(order.getId(), order.getUserEmail(), "ORDER_CANCELLED", "Your order was cancelled. Reason: " + reason));
    }

    private OrderEntity find(UUID id) { return repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Order not found: " + id)); }

    private List<OrderItemEvent> toItemEvents(OrderEntity order) {
        return order.getItems().stream().map(i -> new OrderItemEvent(i.getProductId(), i.getQuantity(), i.getUnitPrice())).toList();
    }

    private OrderResponse toResponse(OrderEntity order) {
        List<OrderItemResponse> items = order.getItems().stream().map(i -> new OrderItemResponse(i.getProductId(), i.getQuantity(), i.getUnitPrice())).toList();
        return new OrderResponse(order.getId(), order.getUserEmail(), order.getTotalAmount(), order.getStatus(), order.getFailureReason(), order.getCreatedAt(), items);
    }
}
