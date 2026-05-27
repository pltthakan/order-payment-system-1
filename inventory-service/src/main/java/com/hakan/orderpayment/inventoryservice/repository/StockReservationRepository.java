package com.hakan.orderpayment.inventoryservice.repository;
import com.hakan.orderpayment.inventoryservice.domain.*;import org.springframework.data.jpa.repository.JpaRepository;import java.util.*;
public interface StockReservationRepository extends JpaRepository<StockReservation, Long> { List<StockReservation> findByOrderIdAndStatus(UUID orderId, ReservationStatus status); }
