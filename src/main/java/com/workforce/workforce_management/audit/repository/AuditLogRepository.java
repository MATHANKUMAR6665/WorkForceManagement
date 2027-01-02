package com.workforce.workforce_management.audit.repository;

import com.workforce.workforce_management.audit.entity.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuditLogRepository extends JpaRepository<AuditLog,Long> {
}
