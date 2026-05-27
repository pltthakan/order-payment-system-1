package com.hakan.orderpayment.userservice.web;

import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InternalInfoController {

    @Value("${spring.application.name}")
    private String applicationName;

    @Value("${server.port}")
    private String port;

    @GetMapping("/internal/info")
    public Map<String, Object> info() {
        return Map.of(
                "service", applicationName,
                "port", port,
                "status", "user-service-ready",
                "features", Map.of(
                        "register", "/api/auth/register",
                        "login", "/api/auth/login",
                        "currentUser", "/api/users/me",
                        "adminCheck", "/api/users/admin/check"
                )
        );
    }
}
