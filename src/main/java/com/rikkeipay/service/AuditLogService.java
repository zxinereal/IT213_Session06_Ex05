package com.rikkeipay.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class AuditLogService {
    @Async("securityContextTaskExecutor")
    public void writeAuditLog(String toAccount, double amount) {
        String currentUser = SecurityContextHolder.getContext().getAuthentication().getName();
        System.out.printf("[%s] Audit: %s transferred %.0f to %s%n", Thread.currentThread().getName(), currentUser, amount, toAccount);
        try { Thread.sleep(2000); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        System.out.printf("[%s] Audit log saved for %s%n", Thread.currentThread().getName(), toAccount);
    }
}
