# Bài 5 – `@Async`, proxy và SecurityContext

## Nguyên nhân gốc rễ

`this.writeAuditLog(...)` là self-invocation: lời gọi không đi qua Spring AOP proxy, vì vậy interceptor `@Async` không chạy và `Thread.sleep(2000)` chặn thread API.

Ngay cả khi lời gọi đi qua proxy, `SecurityContextHolder` mặc định dùng `ThreadLocal`. Worker thread của executor là thread khác, nên không có Authentication của request thread và lệnh `.getAuthentication().getName()` gây `NullPointerException`.

## Cách refactor

- Tách `AuditLogService` thành Spring bean riêng; gọi bean này từ `BankTransactionService` để đi qua proxy `@Async`.
- `AsyncConfig` bọc `ThreadPoolTaskExecutor` bởi `DelegatingSecurityContextAsyncTaskExecutor`. Lớp bọc sao chép SecurityContext tại lúc submit task, sau đó đặt/xóa đúng context trong worker thread.

Chạy `mvn spring-boot:run`. Log minh chứng mẫu:

```text
[main] Core Banking: transferred 500000 to 987654321
[main] API flow returned without waiting for audit
[rikkeipay-audit-1] Audit: rikkei.user transferred 500000 to 987654321
[rikkeipay-audit-1] Audit log saved for 987654321
```
