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
        this.memberId = Objects.requireNonNull(memberId, "memberId must not be null");
        this.tokenHash = Objects.requireNonNull(tokenHash, "tokenHash must not be null");
        this.expiresAt = Objects.requireNonNull(expiresAt, "expiresAt must not be null");
        this.createdAt = Objects.requireNonNull(createdAt, "createdAt must not be null");
        this.lastUsedAt = lastUsedAt;
        this.revokedAt = revokedAt;

        if (!expiresAt.isAfter(createdAt)) {
            throw new IllegalArgumentException("refresh token expiresAt must be after createdAt");
        }
    }

    public void use(LocalDateTime usedAt) {
        if (!isUsableAt(usedAt)) {
            throw new IllegalStateException("refresh token is not usable");
        }

        lastUsedAt = Objects.requireNonNull(usedAt, "usedAt must not be null");
    }

    public void revoke(LocalDateTime revokedAt) {
        if (isRevoked()) {
            return;
        }

        this.revokedAt = Objects.requireNonNull(revokedAt, "revokedAt must not be null");
    }

    public boolean isUsableAt(LocalDateTime now) {
        Objects.requireNonNull(now, "now must not be null");
        return !isRevoked() && expiresAt.isAfter(now);
    }

    public boolean isExpired(LocalDateTime now) {
        Objects.requireNonNull(now, "now must not be null");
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
