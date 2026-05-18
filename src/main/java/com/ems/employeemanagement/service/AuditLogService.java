package com.ems.employeemanagement.service;

import com.ems.employeemanagement.entity.AuditLog;
import com.ems.employeemanagement.repository.AuditLogRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AuditLogService {

    private final AuditLogRepository auditLogRepository;

    public AuditLogService(AuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }

    public void logAction(String action, String targetEntity, String details) {
        String username = "System";
        if (SecurityContextHolder.getContext().getAuthentication() != null) {
            username = SecurityContextHolder.getContext().getAuthentication().getName();
        }

        AuditLog log = AuditLog.builder()
                .action(action)
                .performedBy(username)
                .targetEntity(targetEntity)
                .details(details)
                .timestamp(LocalDateTime.now())
                .build();
                
        auditLogRepository.save(log);
    }
    
    public List<AuditLog> getRecentLogs() {
        return auditLogRepository.findTop50ByOrderByTimestampDesc();
    }
}
