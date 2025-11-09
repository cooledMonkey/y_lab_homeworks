package service;

import entity.AuditRecord;

import java.util.List;

public interface AuditService {
    public void save(AuditRecord auditRecord);

    public List<AuditRecord> findAll();
}
