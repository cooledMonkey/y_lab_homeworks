package controller;

import entity.AuditRecord;
import service.AuditService;
import service.impl.AuditServiceImpl;

import java.util.List;

public class AuditController {
    private AuditService auditService;

    public AuditController(AuditService auditService) {
        this.auditService = auditService;
    }

    public void findAll(){
        List<AuditRecord> auditRecords =  auditService.findAll();
        for(int i = 0; i < auditRecords.size(); i++){
            System.out.println((i + 1) + ". " + auditRecords.get(i));
        }
    }
}
