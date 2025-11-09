package repository;

import entity.AuditRecord;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class AuditRecordRepository {
    List<AuditRecord> data = new ArrayList<>();

    public void save(AuditRecord auditRecord){
        auditRecord.setId(UUID.randomUUID().toString());
        data.add(auditRecord);
    }

    public List<AuditRecord> findAll(){
        return data;
    }
}
