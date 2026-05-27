package com.hakan.orderpayment.inventoryservice.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hakan.orderpayment.inventoryservice.domain.*;
import com.hakan.orderpayment.inventoryservice.dto.*;
import com.hakan.orderpayment.inventoryservice.event.*;
import com.hakan.orderpayment.inventoryservice.repository.*;
import org.slf4j.*;import org.springframework.kafka.annotation.KafkaListener;import org.springframework.kafka.core.KafkaTemplate;import org.springframework.stereotype.Service;import org.springframework.transaction.annotation.Transactional;
import java.util.*;

@Service
public class InventoryService {
    private static final Logger log = LoggerFactory.getLogger(InventoryService.class);
    private final InventoryItemRepository inventoryRepository; private final StockReservationRepository reservationRepository; private final KafkaTemplate<String,Object> kafkaTemplate; private final ObjectMapper objectMapper;
    public InventoryService(InventoryItemRepository inventoryRepository, StockReservationRepository reservationRepository, KafkaTemplate<String,Object> kafkaTemplate, ObjectMapper objectMapper){this.inventoryRepository=inventoryRepository;this.reservationRepository=reservationRepository;this.kafkaTemplate=kafkaTemplate;this.objectMapper=objectMapper;}

    @Transactional public InventoryResponse upsert(InventoryRequest request){ InventoryItem item = inventoryRepository.findByProductId(request.productId()).orElseGet(InventoryItem::new); item.setProductId(request.productId()); item.setAvailableQuantity(request.availableQuantity()); if(item.getReservedQuantity()==null) item.setReservedQuantity(0); return toResponse(inventoryRepository.save(item)); }
    @Transactional(readOnly=true) public List<InventoryResponse> list(){ return inventoryRepository.findAll().stream().map(this::toResponse).toList(); }
    @Transactional(readOnly=true) public InventoryResponse getByProductId(Long productId){ return inventoryRepository.findByProductId(productId).map(this::toResponse).orElseThrow(()->new IllegalArgumentException("Inventory not found for product "+productId)); }

    @KafkaListener(topics = Topics.ORDER_CREATED)
    @Transactional
    public void onOrderCreated(String payload) throws Exception {
        OrderCreatedEvent event = objectMapper.readValue(payload, OrderCreatedEvent.class);
        try {
            for (OrderItemEvent orderItem : event.items()) {
                InventoryItem stock = inventoryRepository.findByProductId(orderItem.productId()).orElseThrow(() -> new IllegalArgumentException("No stock for product " + orderItem.productId()));
                if (stock.getAvailableQuantity() < orderItem.quantity()) throw new IllegalArgumentException("Insufficient stock for product " + orderItem.productId());
            }
            for (OrderItemEvent orderItem : event.items()) {
                InventoryItem stock = inventoryRepository.findByProductId(orderItem.productId()).orElseThrow();
                stock.reserve(orderItem.quantity());
                inventoryRepository.save(stock);
                StockReservation reservation = new StockReservation(); reservation.setOrderId(event.orderId()); reservation.setProductId(orderItem.productId()); reservation.setQuantity(orderItem.quantity()); reservation.setStatus(ReservationStatus.RESERVED); reservationRepository.save(reservation);
            }
            kafkaTemplate.send(Topics.STOCK_RESERVED, event.orderId().toString(), new StockReservedEvent(event.orderId(), event.userEmail()));
            log.info("Stock reserved for order {}", event.orderId());
        } catch (Exception ex) {
            kafkaTemplate.send(Topics.STOCK_RESERVATION_FAILED, event.orderId().toString(), new StockReservationFailedEvent(event.orderId(), event.userEmail(), ex.getMessage()));
        }
    }

    @KafkaListener(topics = Topics.ORDER_CANCELLED)
    @Transactional
    public void onOrderCancelled(String payload) throws Exception { OrderCancelledEvent event = objectMapper.readValue(payload, OrderCancelledEvent.class); release(event.orderId()); }

    @KafkaListener(topics = Topics.ORDER_PAID)
    @Transactional
    public void onOrderPaid(String payload) throws Exception { OrderPaidEvent event = objectMapper.readValue(payload, OrderPaidEvent.class); confirm(event.orderId()); }

    private void release(UUID orderId){ for(StockReservation r: reservationRepository.findByOrderIdAndStatus(orderId, ReservationStatus.RESERVED)){ InventoryItem item = inventoryRepository.findByProductId(r.getProductId()).orElseThrow(); item.release(r.getQuantity()); r.setStatus(ReservationStatus.RELEASED); inventoryRepository.save(item); reservationRepository.save(r);} }
    private void confirm(UUID orderId){ for(StockReservation r: reservationRepository.findByOrderIdAndStatus(orderId, ReservationStatus.RESERVED)){ InventoryItem item = inventoryRepository.findByProductId(r.getProductId()).orElseThrow(); item.confirm(r.getQuantity()); r.setStatus(ReservationStatus.CONFIRMED); inventoryRepository.save(item); reservationRepository.save(r);} }
    private InventoryResponse toResponse(InventoryItem item){ return new InventoryResponse(item.getId(), item.getProductId(), item.getAvailableQuantity(), item.getReservedQuantity(), item.getStatus()); }
}
