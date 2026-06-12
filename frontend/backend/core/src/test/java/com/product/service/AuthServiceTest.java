package com.product.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.product.auth.AuthToken;
import com.product.auth.RefreshToken;
import com.product.auth.TokenHash;
import com.product.dto.request.LoginRequest;
import com.product.dto.response.AuthTokensResponse;
import com.product.mapper.AuthMapper;
import com.product.member.Email;
import com.product.member.Member;
import com.product.member.MemberId;
import com.product.member.MemberRole;
import com.product.member.Password;
import com.product.member.PasswordHash;
import com.product.port.MemberRepositoryPort;
import com.product.port.PasswordEncoderPort;
import com.product.port.RefreshTokenGeneratorPort;
import com.product.port.RefreshTokenHasherPort;
import com.product.port.RefreshTokenRepositoryPort;
import com.product.port.TokenIssuerPort;
import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mapstruct.factory.Mappers;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    private static final Clock FIXED_CLOCK = Clock.fixed(
        Instant.parse("2026-06-12T01:00:00Z"),
        ZoneOffset.UTC
    );

    @Mock
    private MemberRepositoryPort memberRepositoryPort;

    @Mock
    private PasswordEncoderPort passwordEncoderPort;

    @Mock
    private TokenIssuerPort tokenIssuerPort;

    @Mock
    private RefreshTokenGeneratorPort refreshTokenGeneratorPort;

    @Mock
    private RefreshTokenHasherPort refreshTokenHasherPort;

    @Mock
    private RefreshTokenRepositoryPort refreshTokenRepositoryPort;

    private final AuthMapper authMapper = Mappers.getMapper(AuthMapper.class);

    @Test
    void loginReturnsTokenResponseDtoAndStoresRefreshTokenHash() {
        LocalDateTime now = LocalDateTime.ofInstant(FIXED_CLOCK.instant(), FIXED_CLOCK.getZone());
        Member member = Member.restore(
            new MemberId(1L),
            new Email("user@product.test"),
            new PasswordHash("{bcrypt}hash"),
            MemberRole.USER,
            now,
            now
        );
        TokenBundleService tokenBundleService = new TokenBundleService(
            tokenIssuerPort,
            refreshTokenGeneratorPort,
            refreshTokenHasherPort,
            refreshTokenRepositoryPort,
            authMapper,
            Duration.ofDays(14)
        );
        LoginService loginService = new LoginService(
            memberRepositoryPort,
            passwordEncoderPort,
            tokenBundleService,
            FIXED_CLOCK
        );

        when(memberRepositoryPort.findByEmail(new Email("user@product.test"))).thenReturn(Optional.of(member));
        when(passwordEncoderPort.matches(new Password("Password1!"), member.passwordHash())).thenReturn(true);
        when(tokenIssuerPort.issueAccessToken(member, now)).thenReturn(
            new AuthToken("access-token", now, now.plusMinutes(30))
        );
        when(refreshTokenGeneratorPort.generate()).thenReturn("refresh-token");
        when(refreshTokenHasherPort.hash("refresh-token")).thenReturn(new TokenHash("refresh-token-hash"));

        AuthTokensResponse response = loginService.login(
            new LoginRequest("user@product.test", "Password1!")
        );

        assertThat(response.accessToken()).isEqualTo("access-token");
        assertThat(response.refreshToken()).isEqualTo("refresh-token");
        assertThat(response.refreshTokenExpiresAt()).isEqualTo(now.plusDays(14));
        verify(refreshTokenRepositoryPort).save(any(RefreshToken.class));
    }
}
