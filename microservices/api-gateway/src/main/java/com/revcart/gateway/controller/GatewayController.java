package com.revcart.gateway.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.HashMap;
import java.util.Map;

@RestController
public class GatewayController {

    @GetMapping("/")
    public Map<String, Object> home() {
        Map<String, Object> response = new HashMap<>();
        response.put("service", "RevCart API Gateway");
        response.put("status", "UP");
        response.put("message", "Welcome to RevCart API Gateway");
        
        Map<String, String> availableRoutes = new HashMap<>();
        availableRoutes.put("Authentication", "/api/auth/**");
        availableRoutes.put("Users", "/api/users/**");
        availableRoutes.put("Products", "/api/products/**");
        availableRoutes.put("Cart", "/api/cart/**");
        availableRoutes.put("Orders", "/api/orders/**");
        availableRoutes.put("Payments", "/api/payments/**");
        availableRoutes.put("Notifications", "/api/notifications/**");
        availableRoutes.put("Delivery", "/api/delivery/**");
        availableRoutes.put("Analytics", "/api/analytics/**");
        availableRoutes.put("Admin", "/api/admin/**");
        
        response.put("routes", availableRoutes);
        return response;
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "UP");
        response.put("service", "api-gateway");
        return response;
    }
}