package com.product.clienthttp.config;

import com.product.clienthttp.HttpExchangeInternalApiClient;
import com.product.clienthttp.InternalApiClient;
import com.product.clienthttp.InternalApiHttpExchangeClient;
import com.product.clienthttp.exception.InternalApiClientException;
import io.github.resilience4j.circuitbreaker.CircuitBreaker;
import io.github.resilience4j.circuitbreaker.CircuitBreakerConfig;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.util.StreamUtils;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

@Configuration
@EnableConfigurationProperties(InternalApiProperties.class)
public class ClientHttpConfig {

    @Bean
    public InternalApiHttpExchangeClient internalApiHttpExchangeClient(InternalApiProperties internalApiProperties) {
        RestClient restClient = RestClient.builder()
            .baseUrl(internalApiProperties.getBaseUrl())
            .defaultHeader("X-Internal-Channel", internalApiProperties.getChannel())
            .defaultHeader("X-Internal-Authorization", internalApiProperties.getAuthKey())
            .defaultHeader(HttpHeaders.ACCEPT, "application/json")
            .defaultStatusHandler(HttpStatusCode::isError, this::handleError)
            .build();

        return HttpServiceProxyFactory
            .builderFor(RestClientAdapter.create(restClient))
            .build()
            .createClient(InternalApiHttpExchangeClient.class);
    }

    @Bean
    public CircuitBreaker internalApiCircuitBreaker(InternalApiProperties internalApiProperties) {
        CircuitBreakerConfig config = CircuitBreakerConfig.custom()
            .failureRateThreshold(internalApiProperties.getCircuitBreakerFailureRateThreshold())
            .slidingWindowSize(internalApiProperties.getCircuitBreakerSlidingWindowSize())
            .minimumNumberOfCalls(internalApiProperties.getCircuitBreakerMinimumNumberOfCalls())
            .permittedNumberOfCallsInHalfOpenState(internalApiProperties.getCircuitBreakerPermittedNumberOfCallsInHalfOpenState())
            .waitDurationInOpenState(internalApiProperties.getCircuitBreakerWaitDurationInOpenState())
            .recordException(this::isCircuitBreakerFailure)
            .build();

        return CircuitBreaker.of("internalApi", config);
    }

    @Bean
    public InternalApiClient internalApiClient(
        InternalApiHttpExchangeClient internalApiHttpExchangeClient,
        CircuitBreaker internalApiCircuitBreaker
    ) {
        return new HttpExchangeInternalApiClient(internalApiHttpExchangeClient, internalApiCircuitBreaker);
    }

    private void handleError(
        org.springframework.http.HttpRequest request,
        ClientHttpResponse response
    ) throws IOException {
        String responseBody = StreamUtils.copyToString(response.getBody(), StandardCharsets.UTF_8);

        throw new InternalApiClientException(response.getStatusCode().value(), responseBody);
    }

    private boolean isCircuitBreakerFailure(Throwable exception) {
        if (exception instanceof InternalApiClientException internalApiClientException) {
            return internalApiClientException.statusCode() >= 500;
        }

        return true;
    }
}
