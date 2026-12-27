package com.ecommerce.orderservice.config;
import org.springframework.context.annotation.Bean; import org.springframework.context.annotation.Configuration;
import io.github.resilience4j.circuitbreaker.CircuitBreakerConfig; import java.time.Duration;
@Configuration public class ResilienceConfig {
 @Bean public CircuitBreakerConfig orderCircuitBreakerConfig(){return CircuitBreakerConfig.custom().failureRateThreshold(50).slidingWindowSize(10).waitDurationInOpenState(Duration.ofSeconds(10)).build();}
}
