package com.rikkeipay;
import com.rikkeipay.service.BankTransactionService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
@Configuration class DemoRunner {
 @Bean CommandLineRunner demo(BankTransactionService service) { return args -> {
   SecurityContextHolder.getContext().setAuthentication(new UsernamePasswordAuthenticationToken("rikkei.user", "N/A"));
   service.executeTransfer("987654321", 500_000);
   Thread.sleep(2500); // only keeps this command-line demo alive long enough to show the worker log
 }; }
}
