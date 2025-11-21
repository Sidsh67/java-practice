package com.sse.client.config;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public ExecutorService sseExecutor() {
        // You can choose the type of executor you need, e.g., fixed thread pool
        return Executors.newFixedThreadPool(4);
    }
}