package com.hakan.orderpayment.inventoryservice.domain;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "inventory_items", uniqueConstraints = @UniqueConstraint(columnNames = "product_id"))
public class InventoryItem {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(name = "product_id", nullable = false) private Long productId;
    @Column(nullable = false) private Integer availableQuantity;
    @Column(nullable = false) private Integer reservedQuantity;
    @Enumerated(EnumType.STRING) @Column(nullable = false) private InventoryStatus status;
    private Instant updatedAt;
    @PrePersist @PreUpdate void touch(){ updatedAt = Instant.now(); }
    public Long getId(){return id;} public Long getProductId(){return productId;} public void setProductId(Long productId){this.productId=productId;} public Integer getAvailableQuantity(){return availableQuantity;} public void setAvailableQuantity(Integer q){this.availableQuantity=q; updateStatus();} public Integer getReservedQuantity(){return reservedQuantity;} public void setReservedQuantity(Integer q){this.reservedQuantity=q; updateStatus();} public InventoryStatus getStatus(){return status;} public void setStatus(InventoryStatus status){this.status=status;} public Instant getUpdatedAt(){return updatedAt;}
    public void reserve(int quantity){ if(availableQuantity < quantity) throw new IllegalArgumentException("Insufficient stock for product " + productId); availableQuantity -= quantity; reservedQuantity += quantity; updateStatus(); }
    public void release(int quantity){ reservedQuantity = Math.max(0, reservedQuantity - quantity); availableQuantity += quantity; updateStatus(); }
    public void confirm(int quantity){ reservedQuantity = Math.max(0, reservedQuantity - quantity); updateStatus(); }
    private void updateStatus(){ if(availableQuantity == null || reservedQuantity == null) return; if(availableQuantity <= 0) status = InventoryStatus.OUT_OF_STOCK; else if(reservedQuantity > 0) status = InventoryStatus.RESERVED; else status = InventoryStatus.AVAILABLE; }
}
