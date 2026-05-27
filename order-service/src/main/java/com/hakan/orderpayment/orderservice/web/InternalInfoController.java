package com.hakan.orderpayment.orderservice.web;
import org.springframework.beans.factory.annotation.Value;import org.springframework.web.bind.annotation.*;import java.util.Map;
@RestController @RequestMapping("/internal") public class InternalInfoController { @Value("${spring.application.name}") String appName; @Value("${server.port}") String port; @GetMapping("/info") public Map<String,String> info(){return Map.of("service",appName,"port",port,"status","running");}}
