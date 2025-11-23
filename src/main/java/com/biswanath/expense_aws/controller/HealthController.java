package com.biswanath.expense_aws.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HealthController {

    @Value("${app.version}")
    private String version;

    @Value("${app.environment}")
    private String environment;

    @GetMapping("/api/expenses/version")
    public Map<String,String> version(){
        return Map.of(
            "version", version,
            "environment", environment
        );
    }

    @GetMapping("/api/expenses/health")
    public HealthResponse health(){
        return new HealthResponse("OK","Expense AWS is running smoothly");
    }

    public record HealthResponse(String status, String message) {}
}
