package com.product.service;

import com.product.auth.AuthToken;
import com.product.auth.RefreshToken;
import com.product.auth.TokenHash;
import com.product.dto.response.AuthTokensResponse;
import com.product.exception.CoreException;
import com.product.mapper.AuthMapper;
import com.product.member.Member;
import com.product.member.MemberId;
import com.product.port.RefreshTokenGeneratorPort;
import com.product.port.RefreshTokenHasherPort;
import com.product.port.RefreshTokenRepositoryPort;
import com.product.port.TokenIssuerPort;
import com.product.type.CoreErrorType;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Objects;

public class TokenBundleService {

    private final TokenIssuerPort tokenIssuerPort;
    private final RefreshTokenGeneratorPort refreshTokenGeneratorPort;
    private final RefreshTokenHasherPort refreshTokenHasherPort;
    private final RefreshTokenRepositoryPort refreshTokenRepositoryPort;
    private final AuthMapper authMapper;
    private final Duration refreshTokenTtl;

    public TokenBundleService(
        TokenIssuerPort tokenIssuerPort,
        RefreshTokenGeneratorPort refreshTokenGeneratorPort,
        RefreshTokenHasherPort refreshTokenHasherPort,
        RefreshTokenRepositoryPort refreshTokenRepositoryPort,
        AuthMapper authMapper,
        Duration refreshTokenTtl
    ) {
        this.tokenIssuerPort = Objects.requireNonNull(tokenIssuerPort, "tokenIssuerPort must not be null");
        this.refreshTokenGeneratorPort = Objects.requireNonNull(refreshTokenGeneratorPort, "refreshTokenGeneratorPort must not be null");
        this.refreshTokenHasherPort = Objects.requireNonNull(refreshTokenHasherPort, "refreshTokenHasherPort must not be null");
        this.refreshTokenRepositoryPort = Objects.requireNonNull(refreshTokenRepositoryPort, "refreshTokenRepositoryPort must not be null");
        this.authMapper = Objects.requireNonNull(authMapper, "authMapper must not be null");
        this.refreshTokenTtl = Objects.requireNonNull(refreshTokenTtl, "refreshTokenTtl must not be null");
    }

    public AuthTokensResponse issue(Member member, LocalDateTime issuedAt) {
        MemberId memberId = member.id();
        if (memberId == null) {
            throw new CoreException(CoreErrorType.MEMBER_ID_REQUIRED);
        }

        AuthToken accessToken = tokenIssuerPort.issueAccessToken(member, issuedAt);
        String refreshToken = refreshTokenGeneratorPort.generate();
        TokenHash tokenHash = refreshTokenHasherPort.hash(refreshToken);
        LocalDateTime refreshTokenExpiresAt = issuedAt.plus(refreshTokenTtl);

        refreshTokenRepositoryPort.save(
            RefreshToken.issue(memberId, tokenHash, issuedAt, refreshTokenExpiresAt)
        );

        return authMapper.toResponse(accessToken, refreshToken, refreshTokenExpiresAt);
    }
}
