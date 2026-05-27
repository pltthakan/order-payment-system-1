package com.hakan.orderpayment.inventoryservice.dto;
import com.hakan.orderpayment.inventoryservice.domain.InventoryStatus;
public record InventoryResponse(Long id, Long productId, Integer availableQuantity, Integer reservedQuantity, InventoryStatus status) {}
