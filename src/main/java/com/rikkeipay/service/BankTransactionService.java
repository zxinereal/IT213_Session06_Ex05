package com.rikkeipay.service;

import org.springframework.stereotype.Service;

@Service
public class BankTransactionService {
    private final AuditLogService auditLogService;
    public BankTransactionService(AuditLogService auditLogService) { this.auditLogService = auditLogService; }
    public void executeTransfer(String toAccount, double amount) {
        System.out.printf("[%s] Core Banking: transferred %.0f to %s%n", Thread.currentThread().getName(), amount, toAccount);
        // External-bean invocation goes through Spring's @Async proxy.
        auditLogService.writeAuditLog(toAccount, amount);
        System.out.printf("[%s] API flow returned without waiting for audit%n", Thread.currentThread().getName());
    }
}
