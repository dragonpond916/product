package com.product.display.auth;

import com.product.display.config.RefreshTokenCookieProperties;
import jakarta.servlet.http.HttpServletResponse;
import java.time.Duration;
import java.util.Objects;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.stereotype.Component;

@Component
public class RefreshTokenCookieManager {

    private final RefreshTokenCookieProperties properties;

    public RefreshTokenCookieManager(RefreshTokenCookieProperties properties) {
        this.properties = Objects.requireNonNull(properties, "properties must not be null");
    }

    public void add(HttpServletResponse response, String refreshToken) {
        response.addHeader(
            HttpHeaders.SET_COOKIE,
            createCookie(refreshToken, properties.getMaxAge()).toString()
        );
    }

    public void expire(HttpServletResponse response) {
        response.addHeader(
            HttpHeaders.SET_COOKIE,
            createCookie("", Duration.ZERO).toString()
        );
    }

    public String cookieName() {
        return properties.getName();
    }

    private ResponseCookie createCookie(String value, Duration maxAge) {
        return ResponseCookie.from(properties.getName(), value)
            .httpOnly(properties.isHttpOnly())
            .secure(properties.isSecure())
            .sameSite(properties.getSameSite())
            .path(properties.getPath())
            .maxAge(maxAge)
            .build();
    }
}
