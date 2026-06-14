package com.product.auth;

import com.product.member.MemberId;
import java.time.LocalDateTime;
import java.util.Objects;

public class RefreshToken {

    private final RefreshTokenId id;
    private final MemberId memberId;
    private final TokenHash tokenHash;
    private final LocalDateTime expiresAt;
    private final LocalDateTime createdAt;
    private LocalDateTime lastUsedAt;
    private LocalDateTime revokedAt;

    public static RefreshToken issue(MemberId memberId, TokenHash tokenHash, LocalDateTime now, LocalDateTime expiresAt) {
        return new RefreshToken(null, memberId, tokenHash, expiresAt, now, null, null);
    }

    public static RefreshToken restore(
        RefreshTokenId id,
        MemberId memberId,
        TokenHash tokenHash,
        LocalDateTime expiresAt,
        LocalDateTime createdAt,
        LocalDateTime lastUsedAt,
        LocalDateTime revokedAt
    ) {
        return new RefreshToken(id, memberId, tokenHash, expiresAt, createdAt, lastUsedAt, revokedAt);
    }

    private RefreshToken(
        RefreshTokenId id,
        MemberId memberId,
        TokenHash tokenHash,
        LocalDateTime expiresAt,
        LocalDateTime createdAt,
        LocalDateTime lastUsedAt,
        LocalDateTime revokedAt
    ) {
        this.id = id;
        this.memberId = Objects.requireNonNull(memberId, "회원 ID는 필수입니다.");
        this.tokenHash = Objects.requireNonNull(tokenHash, "토큰 해시는 필수입니다.");
        this.expiresAt = Objects.requireNonNull(expiresAt, "리프레시 토큰 만료일시는 필수입니다.");
        this.createdAt = Objects.requireNonNull(createdAt, "리프레시 토큰 생성일시는 필수입니다.");
        this.lastUsedAt = lastUsedAt;
        this.revokedAt = revokedAt;

        if (!expiresAt.isAfter(createdAt)) {
            throw new IllegalArgumentException("리프레시 토큰 만료일시는 생성일시 이후여야 합니다.");
        }
    }

    public void use(LocalDateTime usedAt) {
        if (!isUsableAt(usedAt)) {
            throw new IllegalStateException("사용할 수 없는 리프레시 토큰입니다.");
        }

        lastUsedAt = Objects.requireNonNull(usedAt, "리프레시 토큰 사용일시는 필수입니다.");
    }

    public void revoke(LocalDateTime revokedAt) {
        if (isRevoked()) {
            return;
        }

        this.revokedAt = Objects.requireNonNull(revokedAt, "리프레시 토큰 폐기일시는 필수입니다.");
    }

    public boolean isUsableAt(LocalDateTime now) {
        Objects.requireNonNull(now, "현재 일시는 필수입니다.");
        return !isRevoked() && expiresAt.isAfter(now);
    }

    public boolean isExpired(LocalDateTime now) {
        Objects.requireNonNull(now, "현재 일시는 필수입니다.");
        return !expiresAt.isAfter(now);
    }

    public boolean isRevoked() {
        return revokedAt != null;
    }

    public RefreshTokenId id() {
        return id;
    }

    public MemberId memberId() {
        return memberId;
    }

    public TokenHash tokenHash() {
        return tokenHash;
    }

    public LocalDateTime expiresAt() {
        return expiresAt;
    }

    public LocalDateTime createdAt() {
        return createdAt;
    }

    public LocalDateTime lastUsedAt() {
        return lastUsedAt;
    }

    public LocalDateTime revokedAt() {
        return revokedAt;
    }
}
