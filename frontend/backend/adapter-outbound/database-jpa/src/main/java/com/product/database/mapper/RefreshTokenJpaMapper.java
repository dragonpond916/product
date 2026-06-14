package com.product.database.mapper;

import com.product.auth.RefreshToken;
import com.product.auth.RefreshTokenId;
import com.product.auth.TokenHash;
import com.product.database.entity.MemberJpaEntity;
import com.product.database.entity.RefreshTokenJpaEntity;
import com.product.member.MemberId;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

@Component
public class RefreshTokenJpaMapper {

    public RefreshToken toDomain(RefreshTokenJpaEntity entity) {
        return RefreshToken.restore(
            new RefreshTokenId(entity.id()),
            new MemberId(entity.member().id()),
            new TokenHash(entity.tokenHash()),
            entity.expiresAt(),
            entity.createdAt(),
            entity.lastUsedAt(),
            revokedAtOf(entity)
        );
    }

    public RefreshTokenJpaEntity toEntity(RefreshToken refreshToken, MemberJpaEntity member) {
        Long id = refreshToken.id() == null ? null : refreshToken.id().value();

        return new RefreshTokenJpaEntity(
            id,
            member,
            refreshToken.tokenHash().value(),
            refreshToken.expiresAt(),
            refreshToken.isRevoked(),
            refreshToken.createdAt(),
            refreshToken.lastUsedAt()
        );
    }

    private LocalDateTime revokedAtOf(RefreshTokenJpaEntity entity) {
        if (!entity.revoked()) {
            return null;
        }

        if (entity.lastUsedAt() != null) {
            return entity.lastUsedAt();
        }

        return entity.createdAt();
    }
}
