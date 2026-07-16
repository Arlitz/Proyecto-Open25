package com.open25.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime timestamp;

    private String sourceService;

    private String targetService;

    private String operation;

    private String result;

    private Long responseTimeMs;

    public AuditLog() {
    }

    public Long getId() {
        return id;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getSourceService() {
        return sourceService;
    }

    public String getTargetService() {
        return targetService;
    }

    public String getOperation() {
        return operation;
    }

    public String getResult() {
        return result;
    }

    public Long getResponseTimeMs() {
        return responseTimeMs;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public void setSourceService(String sourceService) {
        this.sourceService = sourceService;
    }

    public void setTargetService(String targetService) {
        this.targetService = targetService;
    }

    public void setOperation(String operation) {
        this.operation = operation;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public void setResponseTimeMs(Long responseTimeMs) {
        this.responseTimeMs = responseTimeMs;
    }
}