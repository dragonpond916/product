package com.product.display.auth;

import com.product.display.exception.DisplayApiAuthException;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

@Component
public class AuthorizationHeaderResolver {

    private static final String BEARER_PREFIX = "Bearer ";

    public String requireAuthorizationHeader(String authorizationHeader) {
        if (!StringUtils.hasText(authorizationHeader)) {
            throw DisplayApiAuthException.accessTokenRequired();
        }

        if (!authorizationHeader.startsWith(BEARER_PREFIX)) {
            throw DisplayApiAuthException.invalidAccessToken();
        }

        return authorizationHeader;
    }

    public String requireAccessToken(String authorizationHeader) {
        return requireAuthorizationHeader(authorizationHeader).substring(BEARER_PREFIX.length());
    }

    public String authorizationHeaderName() {
        return HttpHeaders.AUTHORIZATION;
    }
}
