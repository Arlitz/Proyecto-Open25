package com.open25.config;

import org.springframework.stereotype.Component;

import java.util.LinkedHashMap;
import java.util.Map;

@Component
public class ApiGateway {

    private final Map<String, String> serviceRoutes;

    public ApiGateway() {
        serviceRoutes = new LinkedHashMap<>();

        serviceRoutes.put("Category Service", "/api/categories");
        serviceRoutes.put("Product Service", "/api/products");
        serviceRoutes.put("Customer Service", "/api/customers");
        serviceRoutes.put("Inventory Service", "/api/inventories");
        serviceRoutes.put("PurchaseOrder Service", "/api/orders");
        serviceRoutes.put("OrderDetail Service", "/api/order-details");
        serviceRoutes.put("Payment Service", "/api/payments");
        serviceRoutes.put("Delivery Service", "/api/deliveries");
        serviceRoutes.put("Notification Service", "/api/notifications");
        serviceRoutes.put("Audit Service", "/auditorias");
    }

    public Map<String, Object> routeRequest(
            String serviceName,
            String operation,
            String token
    ) {
        Map<String, Object> response = new LinkedHashMap<>();

        if (!validateRequest(token)) {
            response.put("status", "ERROR");
            response.put("message", "Token no válido");
            return response;
        }

        String baseUrl = serviceRoutes.get(serviceName);

        if (baseUrl == null) {
            response.put("status", "ERROR");
            response.put("message", "Servicio no registrado");
            response.put("serviceName", serviceName);
            return response;
        }

        response.put("status", "SUCCESS");
        response.put("message", "Solicitud enrutada correctamente");
        response.put("serviceName", serviceName);
        response.put("targetUrl", baseUrl);
        response.put("operation", operation);

        return response;
    }

    public boolean validateRequest(String token) {
        return token != null
                && !token.isBlank()
                && token.startsWith("Bearer ");
    }

    public Map<String, String> getRegisteredServices() {
        return serviceRoutes;
    }
}