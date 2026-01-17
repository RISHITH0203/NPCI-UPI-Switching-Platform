package com.example.npci_switch_service.config;

import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import ch.qos.logback.classic.Logger;
import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry;
import io.github.resilience4j.retry.RetryRegistry;
@Configuration
public class Resilience4jEventLogger {
	private static final Logger log =
            (Logger) LoggerFactory.getLogger(Resilience4jEventLogger.class);

    @Bean
    public ApplicationRunner logCircuitBreakerEvents(
            CircuitBreakerRegistry registry) {

        return args -> registry.getAllCircuitBreakers()
                .forEach(cb -> cb.getEventPublisher()
                        .onStateTransition(event ->
                                log.warn("CB {} STATE CHANGE: {}",
                                        cb.getName(),
                                        event.getStateTransition())));
    }

    @Bean
    public ApplicationRunner logRetryEvents(
            RetryRegistry registry) {

        return args -> registry.getAllRetries()
                .forEach(retry -> retry.getEventPublisher()
                        .onRetry(event ->
                                log.warn("RETRY {} ATTEMPT {}",
                                        retry.getName(),
                                        event.getNumberOfRetryAttempts())));
    }

}
