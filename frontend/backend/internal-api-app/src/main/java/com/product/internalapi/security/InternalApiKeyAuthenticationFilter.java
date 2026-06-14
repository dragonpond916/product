package com.product.internalapi.security;

import com.product.internalapi.config.ApiKeyAuthProperties;
import com.product.internalapi.config.ApiKeyAuthProperties.Channel;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.springframework.http.HttpStatus;
import org.springframework.util.AntPathMatcher;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

public class InternalApiKeyAuthenticationFilter extends OncePerRequestFilter {

    private static final String CHANNEL_HEADER = "X-Internal-Channel";
    private static final String AUTHORIZATION_HEADER = "X-Internal-Authorization";
    private static final List<String> PUBLIC_PATHS = List.of(
        "/swagger-ui/**",
        "/v3/api-docs/**",
        "/h2-console",
        "/h2-console/**",
        "/favicon.ico",
        "/error"
    );

    private final ApiKeyAuthProperties properties;
    private final SecurityErrorWriter securityErrorWriter;
    private final AntPathMatcher pathMatcher = new AntPathMatcher();

    public InternalApiKeyAuthenticationFilter(
        ApiKeyAuthProperties properties,
        SecurityErrorWriter securityErrorWriter
    ) {
        this.properties = Objects.requireNonNull(properties, "properties must not be null");
        this.securityErrorWriter = Objects.requireNonNull(securityErrorWriter, "securityErrorWriter must not be null");
    }

    @Override
    protected void doFilterInternal(
        HttpServletRequest request,
        HttpServletResponse response,
        FilterChain filterChain
    ) throws ServletException, IOException {
        String requestPath = request.getRequestURI();

        if (isPublicPath(requestPath) || !properties.requiresAuthentication(requestPath)) {
            filterChain.doFilter(request, response);
            return;
        }

        String channelName = request.getHeader(CHANNEL_HEADER);
        String authKey = request.getHeader(AUTHORIZATION_HEADER);

        if (!StringUtils.hasText(channelName) || !StringUtils.hasText(authKey)) {
            securityErrorWriter.write(
                response,
                HttpStatus.UNAUTHORIZED,
                "INTERNAL_CHANNEL_AUTH_REQUIRED",
                "internal channel authentication is required"
            );
            return;
        }

        Channel channel = findChannel(channelName);
        if (channel == null || !channel.isEnabled() || !channel.matches(requestPath, pathMatcher)) {
            securityErrorWriter.write(
                response,
                HttpStatus.FORBIDDEN,
                "INTERNAL_CHANNEL_FORBIDDEN",
                "internal channel is forbidden"
            );
            return;
        }

        if (!matchesAuthKey(channel.getAuthKey(), authKey)) {
            securityErrorWriter.write(
                response,
                HttpStatus.UNAUTHORIZED,
                "INVALID_INTERNAL_AUTH_KEY",
                "internal channel auth key is invalid"
            );
            return;
        }

        filterChain.doFilter(request, response);
    }

    private boolean isPublicPath(String requestPath) {
        for (String publicPath : PUBLIC_PATHS) {
            if (pathMatcher.match(publicPath, requestPath)) {
                return true;
            }
        }

        return false;
    }

    private Channel findChannel(String channelName) {
        for (Map.Entry<String, Channel> entry : properties.getChannel().entrySet()) {
            if (entry.getKey().equals(channelName)) {
                return entry.getValue();
            }
        }

        return null;
    }

    private boolean matchesAuthKey(String expected, String actual) {
        if (!StringUtils.hasText(expected) || !StringUtils.hasText(actual)) {
            return false;
        }

        byte[] expectedBytes = expected.getBytes(StandardCharsets.UTF_8);
        byte[] actualBytes = actual.getBytes(StandardCharsets.UTF_8);
        return MessageDigest.isEqual(expectedBytes, actualBytes);
    }
}
