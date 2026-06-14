package com.product.auth;

import com.product.exception.ExceptionType;
import com.product.member.MemberId;
import com.product.validation.AuthAssert;
import java.time.LocalDateTime;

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
        this.memberId = AuthAssert.requireNotNull(memberId, ExceptionType.REFRESH_TOKEN_MEMBER_ID_REQUIRED);
        this.tokenHash = AuthAssert.requireNotNull(tokenHash, ExceptionType.REFRESH_TOKEN_HASH_REQUIRED);
        this.expiresAt = AuthAssert.requireNotNull(expiresAt, ExceptionType.REFRESH_TOKEN_EXPIRES_AT_REQUIRED);
        this.createdAt = AuthAssert.requireNotNull(createdAt, ExceptionType.REFRESH_TOKEN_CREATED_AT_REQUIRED);
        this.lastUsedAt = lastUsedAt;
        this.revokedAt = revokedAt;

        AuthAssert.requireAfter(expiresAt, createdAt, ExceptionType.REFRESH_TOKEN_EXPIRES_AFTER_CREATED_AT_REQUIRED);
    }

    public void use(LocalDateTime usedAt) {
        AuthAssert.requireState(isUsableAt(usedAt), ExceptionType.REFRESH_TOKEN_UNUSABLE);

        lastUsedAt = AuthAssert.requireNotNull(usedAt, ExceptionType.REFRESH_TOKEN_USED_AT_REQUIRED);
    }

    public void revoke(LocalDateTime revokedAt) {
        if (isRevoked()) {
            return;
        }

        this.revokedAt = AuthAssert.requireNotNull(revokedAt, ExceptionType.REFRESH_TOKEN_REVOKED_AT_REQUIRED);
    }

    public boolean isUsableAt(LocalDateTime now) {
        AuthAssert.requireNotNull(now, ExceptionType.CURRENT_TIME_REQUIRED);
        return !isRevoked() && expiresAt.isAfter(now);
    }

    public boolean isExpired(LocalDateTime now) {
        AuthAssert.requireNotNull(now, ExceptionType.CURRENT_TIME_REQUIRED);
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
