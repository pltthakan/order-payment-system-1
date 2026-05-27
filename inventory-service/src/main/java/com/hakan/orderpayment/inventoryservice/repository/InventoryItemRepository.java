package com.hakan.orderpayment.inventoryservice.repository;
import com.hakan.orderpayment.inventoryservice.domain.InventoryItem;import org.springframework.data.jpa.repository.JpaRepository;import java.util.Optional;
public interface InventoryItemRepository extends JpaRepository<InventoryItem, Long> { Optional<InventoryItem> findByProductId(Long productId); }
