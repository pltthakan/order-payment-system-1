package com.hakan.orderpayment.apigateway.web;

import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GatewayInfoController {

    @GetMapping("/internal/routes")
    public Map<String, Object> routes() {
        return Map.of(
                "service", "api-gateway",
                "description", "Central entry point for external requests",
                "routes", List.of(
                        "/api/auth/** -> USER-SERVICE",
                        "/api/users/** -> USER-SERVICE",
                        "/api/products/** -> PRODUCT-SERVICE",
                        "/api/orders/** -> ORDER-SERVICE",
                        "/api/inventory/** -> INVENTORY-SERVICE",
                        "/api/payments/** -> PAYMENT-SERVICE",
                        "/api/notifications/** -> NOTIFICATION-SERVICE"
                )
        );
    }
}
