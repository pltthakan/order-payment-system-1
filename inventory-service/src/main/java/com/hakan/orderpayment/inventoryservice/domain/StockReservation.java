package com.hakan.orderpayment.inventoryservice.domain;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "stock_reservations")
public class StockReservation {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable = false) private UUID orderId;
    @Column(nullable = false) private Long productId;
    @Column(nullable = false) private Integer quantity;
    @Enumerated(EnumType.STRING) @Column(nullable = false) private ReservationStatus status;
    private Instant createdAt;
    @PrePersist void prePersist(){ createdAt = Instant.now(); }
    public Long getId(){return id;} public UUID getOrderId(){return orderId;} public void setOrderId(UUID orderId){this.orderId=orderId;} public Long getProductId(){return productId;} public void setProductId(Long productId){this.productId=productId;} public Integer getQuantity(){return quantity;} public void setQuantity(Integer quantity){this.quantity=quantity;} public ReservationStatus getStatus(){return status;} public void setStatus(ReservationStatus status){this.status=status;} public Instant getCreatedAt(){return createdAt;}
}
