package com.product.clienthttp.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "internal-api")
public class InternalApiProperties {

    private String baseUrl = "http://localhost:8081";

    private String channel = "PRODUCT_DISPLAY";

    private String authKey = "Bearer 9f0a4d4d-65b8-48fb-a9b2-e0415a9b5f6d";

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
}
