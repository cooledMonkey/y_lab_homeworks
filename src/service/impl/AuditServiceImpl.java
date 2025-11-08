package service.impl;

import entity.AuditRecord;
import repository.AuditRecordRepository;
import service.AuditService;

import java.util.List;

public class AuditServiceImpl implements AuditService {
    private AuditRecordRepository auditRecordRepository = new AuditRecordRepository();
    @Override
    public void save(AuditRecord auditRecord) {
        auditRecordRepository.save(auditRecord);
    }

    @Override
    public List<AuditRecord> findAll(){
        return auditRecordRepository.findAll();
    }
}
