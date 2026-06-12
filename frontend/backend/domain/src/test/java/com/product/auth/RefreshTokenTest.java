package com.product.auth;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.product.member.MemberId;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

class RefreshTokenTest {

    @Test
    void issueUsableRefreshToken() {
        LocalDateTime now = LocalDateTime.of(2026, 6, 12, 10, 0);
        LocalDateTime expiresAt = now.plusDays(14);

        RefreshToken refreshToken = RefreshToken.issue(
            new MemberId(1L),
            new TokenHash("refresh-token-hash"),
            now,
            expiresAt
        );

        assertThat(refreshToken.isUsableAt(now.plusDays(1))).isTrue();
        assertThat(refreshToken.isExpired(expiresAt)).isTrue();
        assertThat(refreshToken.isRevoked()).isFalse();
    }

    @Test
    void revokedRefreshTokenCannotBeUsed() {
        LocalDateTime now = LocalDateTime.of(2026, 6, 12, 10, 0);
        RefreshToken refreshToken = RefreshToken.issue(
            new MemberId(1L),
            new TokenHash("refresh-token-hash"),
            now,
            now.plusDays(14)
        );

        refreshToken.revoke(now.plusHours(1));

        assertThat(refreshToken.isRevoked()).isTrue();
        assertThat(refreshToken.isUsableAt(now.plusHours(2))).isFalse();
        assertThatThrownBy(() -> refreshToken.use(now.plusHours(2)))
            .isInstanceOf(IllegalStateException.class);
    }
}
