package com.rikkeipay;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;
@EnableAsync @SpringBootApplication public class AsyncSecurityApplication { public static void main(String[] args) { SpringApplication.run(AsyncSecurityApplication.class, args); } }
