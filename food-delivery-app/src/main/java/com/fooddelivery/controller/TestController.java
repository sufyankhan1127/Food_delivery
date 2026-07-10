package com.fooddelivery.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;


@RestController
public class TestController {

    @GetMapping("/api/test")
    public Map<String, String> testApi() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "API is working");
        response.put("timestamp", java.time.LocalDateTime.now().toString());
        return response;
        // Spring Boot auto-converts Map to JSON
    }
}