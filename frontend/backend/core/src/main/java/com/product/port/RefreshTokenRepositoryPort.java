package com.product.port;

import com.product.auth.RefreshToken;
import com.product.auth.TokenHash;
import com.product.member.MemberId;
import java.time.LocalDateTime;
import java.util.Optional;

public interface RefreshTokenRepositoryPort {

    Optional<RefreshToken> findByTokenHash(TokenHash tokenHash);

    RefreshToken save(RefreshToken refreshToken);

    void revokeAllByMemberId(MemberId memberId, LocalDateTime revokedAt);
}
