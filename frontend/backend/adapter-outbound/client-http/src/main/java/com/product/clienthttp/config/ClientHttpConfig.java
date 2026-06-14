package com.product.clienthttp.config;

import com.product.clienthttp.InternalApiClient;
import com.product.clienthttp.WebClientInternalApiClient;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
@EnableConfigurationProperties(InternalApiProperties.class)
public class ClientHttpConfig {

    @Bean
    public InternalApiClient internalApiClient(
        WebClient.Builder webClientBuilder,
        InternalApiProperties internalApiProperties
    ) {
        return new WebClientInternalApiClient(webClientBuilder, internalApiProperties);
    }
}
