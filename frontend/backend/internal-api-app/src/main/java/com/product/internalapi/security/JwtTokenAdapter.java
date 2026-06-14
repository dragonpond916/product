package com.product.internalapi.security;

import com.product.auth.AuthToken;
import com.product.internalapi.config.JwtProperties;
import com.product.member.Member;
import com.product.port.TokenIssuerPort;
import com.product.port.TokenParserPort;
import com.product.port.TokenPrincipal;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.Objects;
import javax.crypto.SecretKey;
import org.springframework.stereotype.Component;

@Component
public class JwtTokenAdapter implements TokenIssuerPort, TokenParserPort {

    private static final String ROLE_CLAIM = "role";

    private final JwtProperties jwtProperties;

    public JwtTokenAdapter(JwtProperties jwtProperties) {
        this.jwtProperties = Objects.requireNonNull(jwtProperties, "jwtProperties must not be null");
    }

    @Override
    public AuthToken issueAccessToken(Member member, LocalDateTime issuedAt) {
        LocalDateTime expiresAt = issuedAt.plus(jwtProperties.getAccessTokenTtl());
        String token = Jwts.builder()
            .issuer(jwtProperties.getIssuer())
            .subject(String.valueOf(member.id().value()))
            .claim(ROLE_CLAIM, member.role().name())
            .issuedAt(toDate(issuedAt))
            .expiration(toDate(expiresAt))
            .signWith(secretKey(), Jwts.SIG.HS256)
            .compact();

        return new AuthToken(token, issuedAt, expiresAt);
    }

    @Override
    public TokenPrincipal parseAccessToken(String accessToken) {
        try {
            Claims claims = Jwts.parser()
                .verifyWith(secretKey())
                .requireIssuer(jwtProperties.getIssuer())
                .build()
                .parseSignedClaims(accessToken)
                .getPayload();

            Long memberId = Long.valueOf(claims.getSubject());
            String role = claims.get(ROLE_CLAIM, String.class);

            return new TokenPrincipal(memberId, role);
        } catch (RuntimeException exception) {
            throw InternalApiAuthException.invalidAccessToken();
        }
    }

    private SecretKey secretKey() {
        return Keys.hmacShaKeyFor(jwtProperties.getSecret().getBytes(StandardCharsets.UTF_8));
    }

    private Date toDate(LocalDateTime localDateTime) {
        return Date.from(localDateTime.atZone(ZoneId.systemDefault()).toInstant());
    }
}
