package com.product.database.mapper;

import com.product.database.entity.MemberJpaEntity;
import com.product.member.Email;
import com.product.member.Member;
import com.product.member.MemberId;
import com.product.member.PasswordHash;
import org.springframework.stereotype.Component;

@Component
public class MemberJpaMapper {

    public Member toDomain(MemberJpaEntity entity) {
        return Member.restore(
            new MemberId(entity.id()),
            new Email(entity.email()),
            new PasswordHash(entity.passwordHash()),
            entity.role(),
            entity.createdAt(),
            entity.updatedAt()
        );
    }

    public MemberJpaEntity toEntity(Member member) {
        Long id = member.id() == null ? null : member.id().value();

        return new MemberJpaEntity(
            id,
            member.email().value(),
            member.passwordHash().value(),
            member.role(),
            member.createdAt(),
            member.updatedAt()
        );
    }
}
