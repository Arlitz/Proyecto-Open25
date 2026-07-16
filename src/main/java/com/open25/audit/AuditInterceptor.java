package com.open25.audit;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuditInterceptor implements HandlerInterceptor {

    private static final Logger logger =
            LoggerFactory.getLogger(AuditInterceptor.class);

    private static final String START_TIME_ATTRIBUTE =
            "auditStartTime";

    private final AuditService auditService;

    public AuditInterceptor(AuditService auditService) {
        this.auditService = auditService;
    }

    @Override
    public boolean preHandle(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler
    ) {

        // Guarda el momento en el que inicia la solicitud.
        request.setAttribute(
                START_TIME_ATTRIBUTE,
                System.currentTimeMillis()
        );

        return true;
    }

    @Override
    public void afterCompletion(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler,
            Exception exception
    ) {

        try {
            Long startTime = (Long) request.getAttribute(
                    START_TIME_ATTRIBUTE
            );

            long responseTimeMs = 0L;

            if (startTime != null) {
                responseTimeMs =
                        System.currentTimeMillis() - startTime;
            }

            String sourceService = determineSourceService(request);
            String targetService = determineTargetService(handler);

            String operation =
                    request.getMethod() + " " + request.getRequestURI();

            int statusCode = response.getStatus();

            String result;

            if (exception != null || statusCode >= 400) {
                result = "ERROR - HTTP " + statusCode;
            } else {
                result = "ÉXITO - HTTP " + statusCode;
            }

            auditService.registerAudit(
                    sourceService,
                    targetService,
                    operation,
                    result,
                    responseTimeMs
            );

            logger.info(
                    "Auditoría registrada: {} -> {}, operación={}, resultado={}, tiempo={} ms",
                    sourceService,
                    targetService,
                    operation,
                    result,
                    responseTimeMs
            );

        } catch (Exception auditException) {

            /*
             * Un error al registrar auditoría no debe interrumpir
             * la respuesta principal del servicio.
             */
            logger.error(
                    "No se pudo registrar la auditoría de la solicitud",
                    auditException
            );
        }
    }

    private String determineSourceService(
            HttpServletRequest request
    ) {

        /*
         * Permite indicar el origen mediante un header.
         * Ejemplo en Postman:
         * X-Source-Service: Postman Client
         */
        String sourceHeader =
                request.getHeader("X-Source-Service");

        if (sourceHeader != null && !sourceHeader.isBlank()) {
            return sourceHeader;
        }

        return "Cliente REST";
    }

    private String determineTargetService(Object handler) {

        if (handler instanceof HandlerMethod handlerMethod) {

            String controllerName =
                    handlerMethod.getBeanType().getSimpleName();

            String serviceName =
                    controllerName.replace("Controller", "Service");

            return splitCamelCase(serviceName);
        }

        return "Spring MVC";
    }

    private String splitCamelCase(String value) {
        return value.replaceAll(
                "([a-z])([A-Z])",
                "$1 $2"
        );
    }
}