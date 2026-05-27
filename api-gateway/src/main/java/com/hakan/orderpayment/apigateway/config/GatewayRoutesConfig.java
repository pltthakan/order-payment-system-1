package com.hakan.orderpayment.apigateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayRoutesConfig {

    @Bean
    public RouteLocator routeLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("user-service", route -> route
                        .path("/api/auth/**", "/api/users/**")
                        .uri("lb://USER-SERVICE"))
                .route("product-service", route -> route
                        .path("/api/products/**")
                        .uri("lb://PRODUCT-SERVICE"))
                .route("order-service", route -> route
                        .path("/api/orders/**")
                        .uri("lb://ORDER-SERVICE"))
                .route("inventory-service", route -> route
                        .path("/api/inventory/**")
                        .uri("lb://INVENTORY-SERVICE"))
                .route("payment-service", route -> route
                        .path("/api/payments/**")
                        .uri("lb://PAYMENT-SERVICE"))
                .route("notification-service", route -> route
                        .path("/api/notifications/**")
                        .uri("lb://NOTIFICATION-SERVICE"))
                .build();
    }
}
