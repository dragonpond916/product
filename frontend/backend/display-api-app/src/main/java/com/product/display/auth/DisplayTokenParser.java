package com.product.display.auth;

import com.product.display.config.DisplayJwtProperties;
import com.product.display.exception.DisplayApiAuthException;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import javax.crypto.SecretKey;
import org.springframework.stereotype.Component;

@Component
public class DisplayTokenParser {

    private static final String ROLE_CLAIM = "role";

    private final DisplayJwtProperties displayJwtProperties;

    public DisplayTokenParser(DisplayJwtProperties displayJwtProperties) {
        this.displayJwtProperties = Objects.requireNonNull(displayJwtProperties, "displayJwtProperties must not be null");
    }

    public DisplayTokenPrincipal parse(String accessToken) {
        try {
            Claims claims = Jwts.parser()
                .verifyWith(secretKey())
                .requireIssuer(displayJwtProperties.getIssuer())
                .build()
                .parseSignedClaims(accessToken)
                .getPayload();

            return new DisplayTokenPrincipal(
                Long.valueOf(claims.getSubject()),
                claims.get(ROLE_CLAIM, String.class)
            );
        } catch (RuntimeException exception) {
            throw DisplayApiAuthException.invalidAccessToken();
        }
    }

    private SecretKey secretKey() {
        return Keys.hmacShaKeyFor(displayJwtProperties.getSecret().getBytes(StandardCharsets.UTF_8));
    }
}
