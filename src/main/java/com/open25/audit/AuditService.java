package com.open25.audit;

import com.open25.model.AuditLog;
import com.open25.repository.AuditLogRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AuditService {

    private final AuditLogRepository auditLogRepository;

    public AuditService(AuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }

    public AuditLog registerAudit(
            String sourceService,
            String targetService,
            String operation,
            String result,
            Long responseTimeMs
    ) {

        AuditLog auditLog = new AuditLog();

        auditLog.setTimestamp(LocalDateTime.now());
        auditLog.setSourceService(sourceService);
        auditLog.setTargetService(targetService);
        auditLog.setOperation(operation);
        auditLog.setResult(result);
        auditLog.setResponseTimeMs(responseTimeMs);

        return auditLogRepository.save(auditLog);
    }

    public List<AuditLog> getAllAudits() {
        return auditLogRepository.findAll();
    }

}