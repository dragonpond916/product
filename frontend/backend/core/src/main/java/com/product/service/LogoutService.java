package com.product.service;

import com.product.auth.RefreshToken;
import com.product.auth.TokenHash;
import com.product.dto.request.LogoutRequest;
import com.product.dto.response.LogoutResponse;
import com.product.exception.CoreException;
import com.product.member.MemberId;
import com.product.port.RefreshTokenHasherPort;
import com.product.port.RefreshTokenRepositoryPort;
import com.product.type.CoreErrorType;
import java.time.Clock;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Optional;

public class LogoutService implements LogoutUseCase {

    private final RefreshTokenRepositoryPort refreshTokenRepositoryPort;
    private final RefreshTokenHasherPort refreshTokenHasherPort;
    private final Clock clock;

    public LogoutService(
        RefreshTokenRepositoryPort refreshTokenRepositoryPort,
        RefreshTokenHasherPort refreshTokenHasherPort,
        Clock clock
    ) {
        this.refreshTokenRepositoryPort = Objects.requireNonNull(refreshTokenRepositoryPort, "refreshTokenRepositoryPort must not be null");
        this.refreshTokenHasherPort = Objects.requireNonNull(refreshTokenHasherPort, "refreshTokenHasherPort must not be null");
        this.clock = Objects.requireNonNull(clock, "clock must not be null");
    }

    @Override
    public LogoutResponse logout(LogoutRequest request) {
        MemberId memberId = new MemberId(request.memberId());
        TokenHash tokenHash = refreshTokenHasherPort.hash(request.refreshToken());
        Optional<RefreshToken> refreshToken = refreshTokenRepositoryPort.findByTokenHash(tokenHash);

        if (refreshToken.isEmpty()) {
            return new LogoutResponse(true);
        }

        revokeRefreshToken(memberId, refreshToken.get());
        return new LogoutResponse(true);
    }

    private void revokeRefreshToken(MemberId memberId, RefreshToken refreshToken) {
        if (!refreshToken.memberId().equals(memberId)) {
            throw new CoreException(CoreErrorType.FORBIDDEN_TOKEN_ACCESS);
        }

        if (refreshToken.isRevoked()) {
            return;
        }

        refreshToken.revoke(LocalDateTime.now(clock));
        refreshTokenRepositoryPort.save(refreshToken);
    }
}
