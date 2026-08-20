package com.rikkeipay.config;

import java.util.concurrent.Executor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.task.AsyncTaskExecutor;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.security.task.DelegatingSecurityContextAsyncTaskExecutor;

@Configuration
public class AsyncConfig {
    @Bean(name = "securityContextTaskExecutor")
    AsyncTaskExecutor securityContextTaskExecutor() {
        ThreadPoolTaskExecutor delegate = new ThreadPoolTaskExecutor();
        delegate.setCorePoolSize(2);
        delegate.setMaxPoolSize(4);
        delegate.setQueueCapacity(100);
        delegate.setThreadNamePrefix("rikkeipay-audit-");
        delegate.initialize();
        // Captures the caller SecurityContext at submission time and restores it in the worker.
        return new DelegatingSecurityContextAsyncTaskExecutor(delegate);
    }
}
