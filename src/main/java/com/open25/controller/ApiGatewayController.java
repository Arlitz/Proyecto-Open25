package com.open25.controller;

import com.open25.config.ApiGateway;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/gateway")
public class ApiGatewayController {

    private final ApiGateway apiGateway;

    public ApiGatewayController(ApiGateway apiGateway) {
        this.apiGateway = apiGateway;
    }

    @PostMapping("/route")
    public Map<String, Object> routeRequest(
            @RequestHeader(value = "Authorization", required = false)
            String token,
            @RequestBody Map<String, String> request
    ) {
        String serviceName = request.get("serviceName");
        String operation = request.get("operation");

        return apiGateway.routeRequest(
                serviceName,
                operation,
                token
        );
    }

    @GetMapping("/services")
    public Map<String, String> getRegisteredServices() {
        return apiGateway.getRegisteredServices();
    }
}