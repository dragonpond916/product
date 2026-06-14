package com.product.internalapi.security;

import com.product.port.TokenParserPort;
import com.product.port.TokenPrincipal;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.Objects;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private static final String BEARER_PREFIX = "Bearer ";
    private static final String ROLE_PREFIX = "ROLE_";

    private final TokenParserPort tokenParserPort;
    private final SecurityErrorWriter securityErrorWriter;

    public JwtAuthenticationFilter(
        TokenParserPort tokenParserPort,
        SecurityErrorWriter securityErrorWriter
    ) {
        this.tokenParserPort = Objects.requireNonNull(tokenParserPort, "tokenParserPort must not be null");
        this.securityErrorWriter = Objects.requireNonNull(securityErrorWriter, "securityErrorWriter must not be null");
    }

    @Override
    protected void doFilterInternal(
        HttpServletRequest request,
        HttpServletResponse response,
        FilterChain filterChain
    ) throws ServletException, IOException {
        String accessToken;

        try {
            accessToken = resolveAccessToken(request);

            if (accessToken != null) {
                authenticate(accessToken);
            }
        } catch (RuntimeException exception) {
            SecurityContextHolder.clearContext();
            securityErrorWriter.write(
                response,
                HttpStatus.UNAUTHORIZED,
                "INVALID_ACCESS_TOKEN",
                "access token is invalid"
            );
            return;
        }

        filterChain.doFilter(request, response);
    }

    private void authenticate(String accessToken) {
        TokenPrincipal tokenPrincipal = tokenParserPort.parseAccessToken(accessToken);
        InternalUserPrincipal principal = new InternalUserPrincipal(
            tokenPrincipal.memberId(),
            tokenPrincipal.role()
        );
        UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
            principal,
            null,
            List.of(new SimpleGrantedAuthority(ROLE_PREFIX + principal.role()))
        );
        SecurityContextHolder.getContext().setAuthentication(authentication);
    }

    private String resolveAccessToken(HttpServletRequest request) {
        String authorization = request.getHeader(HttpHeaders.AUTHORIZATION);
        if (!StringUtils.hasText(authorization)) {
            return null;
        }

        if (!authorization.startsWith(BEARER_PREFIX)) {
            throw InternalApiAuthException.invalidAccessToken();
        }

        return authorization.substring(BEARER_PREFIX.length());
    }
}
