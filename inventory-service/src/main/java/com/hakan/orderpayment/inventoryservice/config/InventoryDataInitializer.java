package com.hakan.orderpayment.inventoryservice.config;
import com.hakan.orderpayment.inventoryservice.dto.InventoryRequest;import com.hakan.orderpayment.inventoryservice.service.InventoryService;import org.springframework.boot.CommandLineRunner;import org.springframework.context.annotation.*;
@Configuration public class InventoryDataInitializer { @Bean CommandLineRunner seedInventory(InventoryService service){ return args -> { service.upsert(new InventoryRequest(1L, 50)); service.upsert(new InventoryRequest(2L, 100)); service.upsert(new InventoryRequest(3L, 25)); }; } }
