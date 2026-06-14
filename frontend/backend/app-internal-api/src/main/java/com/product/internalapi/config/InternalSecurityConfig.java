package com.product.internalapi.config;

import com.product.internalapi.security.InternalApiKeyAuthenticationFilter;
import com.product.internalapi.security.JwtAuthenticationFilter;
import com.product.internalapi.security.SecurityErrorWriter;
import com.product.port.TokenParserPort;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableConfigurationProperties({ApiKeyAuthProperties.class, JwtProperties.class})
public class InternalSecurityConfig {

    @Bean
    public SecurityFilterChain internalSecurityFilterChain(
        HttpSecurity http,
        InternalApiKeyAuthenticationFilter internalApiKeyAuthenticationFilter,
        JwtAuthenticationFilter jwtAuthenticationFilter
    ) throws Exception {
        return http
            .csrf(AbstractHttpConfigurer::disable)
            .cors(Customizer.withDefaults())
            .headers(headers -> headers.frameOptions(frame -> frame.sameOrigin()))
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .formLogin(AbstractHttpConfigurer::disable)
            .httpBasic(AbstractHttpConfigurer::disable)
            .logout(AbstractHttpConfigurer::disable)
            .authorizeHttpRequests(auth -> auth.anyRequest().permitAll())
            .addFilterBefore(internalApiKeyAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
            .addFilterAfter(jwtAuthenticationFilter, InternalApiKeyAuthenticationFilter.class)
            .build();
    }

    @Bean
    public InternalApiKeyAuthenticationFilter internalApiKeyAuthenticationFilter(
        ApiKeyAuthProperties apiKeyAuthProperties,
        SecurityErrorWriter securityErrorWriter
    ) {
        return new InternalApiKeyAuthenticationFilter(apiKeyAuthProperties, securityErrorWriter);
    }

    @Bean
    public JwtAuthenticationFilter jwtAuthenticationFilter(
        TokenParserPort tokenParserPort,
        SecurityErrorWriter securityErrorWriter
    ) {
        return new JwtAuthenticationFilter(tokenParserPort, securityErrorWriter);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService() {
        return username -> {
            throw new UsernameNotFoundException(username);
        };
    }
}
