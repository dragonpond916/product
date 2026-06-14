package com.product.clienthttp.config;

import java.time.Duration;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "internal-api")
public class InternalApiProperties {

    private String baseUrl = "http://localhost:8081";

    private String channel = "PRODUCT_DISPLAY";

    private String authKey = "Bearer 9f0a4d4d-65b8-48fb-a9b2-e0415a9b5f6d";

    private float circuitBreakerFailureRateThreshold = 50.0f;

    private int circuitBreakerSlidingWindowSize = 10;

    private int circuitBreakerMinimumNumberOfCalls = 5;

    private int circuitBreakerPermittedNumberOfCallsInHalfOpenState = 3;

    private Duration circuitBreakerWaitDurationInOpenState = Duration.ofSeconds(10);

    public String getBaseUrl() {
        return baseUrl;
    }

    public void setBaseUrl(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getAuthKey() {
        return authKey;
    }

    public void setAuthKey(String authKey) {
        this.authKey = authKey;
    }

    public float getCircuitBreakerFailureRateThreshold() {
        return circuitBreakerFailureRateThreshold;
    }

    public void setCircuitBreakerFailureRateThreshold(float circuitBreakerFailureRateThreshold) {
        this.circuitBreakerFailureRateThreshold = circuitBreakerFailureRateThreshold;
    }

    public int getCircuitBreakerSlidingWindowSize() {
        return circuitBreakerSlidingWindowSize;
    }

    public void setCircuitBreakerSlidingWindowSize(int circuitBreakerSlidingWindowSize) {
        this.circuitBreakerSlidingWindowSize = circuitBreakerSlidingWindowSize;
    }

    public int getCircuitBreakerMinimumNumberOfCalls() {
        return circuitBreakerMinimumNumberOfCalls;
    }

    public void setCircuitBreakerMinimumNumberOfCalls(int circuitBreakerMinimumNumberOfCalls) {
        this.circuitBreakerMinimumNumberOfCalls = circuitBreakerMinimumNumberOfCalls;
    }

    public int getCircuitBreakerPermittedNumberOfCallsInHalfOpenState() {
        return circuitBreakerPermittedNumberOfCallsInHalfOpenState;
    }

    public void setCircuitBreakerPermittedNumberOfCallsInHalfOpenState(
        int circuitBreakerPermittedNumberOfCallsInHalfOpenState
    ) {
        this.circuitBreakerPermittedNumberOfCallsInHalfOpenState = circuitBreakerPermittedNumberOfCallsInHalfOpenState;
    }

    public Duration getCircuitBreakerWaitDurationInOpenState() {
        return circuitBreakerWaitDurationInOpenState;
    }

    public void setCircuitBreakerWaitDurationInOpenState(Duration circuitBreakerWaitDurationInOpenState) {
        this.circuitBreakerWaitDurationInOpenState = circuitBreakerWaitDurationInOpenState;
    }
}
