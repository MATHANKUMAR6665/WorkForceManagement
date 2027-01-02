
package com.workforce.workforce_management.audit.service;

import com.workforce.workforce_management.audit.entity.AuditLog;
import com.workforce.workforce_management.audit.repository.AuditLogRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class AuditService {

    private final AuditLogRepository auditLogRepository;

    public AuditService(AuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }

    @Transactional
    public void recordAction(
            String entityType,
            Long entityId,
            String action,
            String performedBy) {

        AuditLog auditLog = new AuditLog(
                entityType,
                entityId,
                action,
                performedBy,
                LocalDateTime.now()
        );

        auditLogRepository.save(auditLog);
    }
}
