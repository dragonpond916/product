package com.product.service;

import com.product.auth.RefreshToken;
import com.product.auth.TokenHash;
import com.product.dto.request.ReissueTokenRequest;
import com.product.dto.response.AuthTokensResponse;
import com.product.exception.CoreException;
import com.product.member.Member;
import com.product.port.MemberRepositoryPort;
import com.product.port.RefreshTokenHasherPort;
import com.product.port.RefreshTokenRepositoryPort;
import com.product.type.CoreErrorType;
import java.time.Clock;
import java.time.LocalDateTime;
import java.util.Objects;

public class ReissueTokenService implements ReissueTokenUseCase {

    private final RefreshTokenRepositoryPort refreshTokenRepositoryPort;
    private final RefreshTokenHasherPort refreshTokenHasherPort;
    private final MemberRepositoryPort memberRepositoryPort;
    private final TokenBundleService tokenBundleService;
    private final Clock clock;

    public ReissueTokenService(
        RefreshTokenRepositoryPort refreshTokenRepositoryPort,
        RefreshTokenHasherPort refreshTokenHasherPort,
        MemberRepositoryPort memberRepositoryPort,
        TokenBundleService tokenBundleService,
        Clock clock
    ) {
        this.refreshTokenRepositoryPort = Objects.requireNonNull(refreshTokenRepositoryPort, "refreshTokenRepositoryPort must not be null");
        this.refreshTokenHasherPort = Objects.requireNonNull(refreshTokenHasherPort, "refreshTokenHasherPort must not be null");
        this.memberRepositoryPort = Objects.requireNonNull(memberRepositoryPort, "memberRepositoryPort must not be null");
        this.tokenBundleService = Objects.requireNonNull(tokenBundleService, "tokenBundleService must not be null");
        this.clock = Objects.requireNonNull(clock, "clock must not be null");
    }

    @Override
    public AuthTokensResponse reissue(ReissueTokenRequest request) {
        LocalDateTime now = LocalDateTime.now(clock);
        TokenHash tokenHash = refreshTokenHasherPort.hash(request.refreshToken());
        RefreshToken refreshToken = refreshTokenRepositoryPort.findByTokenHash(tokenHash)
            .orElseThrow(() -> new CoreException(CoreErrorType.REFRESH_TOKEN_NOT_FOUND));

        if (!refreshToken.isUsableAt(now)) {
            throw new CoreException(CoreErrorType.REFRESH_TOKEN_UNUSABLE);
        }

        Member member = memberRepositoryPort.findById(refreshToken.memberId())
            .orElseThrow(() -> new CoreException(CoreErrorType.MEMBER_NOT_FOUND));

        refreshToken.use(now);
        refreshToken.revoke(now);
        refreshTokenRepositoryPort.save(refreshToken);

        return tokenBundleService.issue(member, now);
    }
}
