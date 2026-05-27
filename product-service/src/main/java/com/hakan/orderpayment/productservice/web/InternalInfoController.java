package com.hakan.orderpayment.productservice.web;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
@RequestMapping("/internal")
public class InternalInfoController {
    @Value("${spring.application.name}") private String appName;
    @Value("${server.port}") private String port;
    @GetMapping("/info")
    public Map<String, String> info() { return Map.of("service", appName, "port", port, "status", "running"); }
}
