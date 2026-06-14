package com.product.member;

import com.product.exception.ExceptionType;
import com.product.validation.MemberAssert;
import java.time.LocalDateTime;

public class Member {

    private final MemberId id;
    private final Email email;
    private PasswordHash passwordHash;
    private final MemberRole role;
    private final LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static Member register(Email email, PasswordHash passwordHash, LocalDateTime now) {
        return new Member(null, email, passwordHash, MemberRole.USER, now, now);
    }

    public static Member restore(
        MemberId id,
        Email email,
        PasswordHash passwordHash,
        MemberRole role,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
    ) {
        return new Member(id, email, passwordHash, role, createdAt, updatedAt);
    }

    private Member(
        MemberId id,
        Email email,
        PasswordHash passwordHash,
        MemberRole role,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
    ) {
        this.id = id;
        this.email = MemberAssert.requireNotNull(email, ExceptionType.EMAIL_REQUIRED);
        this.passwordHash = MemberAssert.requireNotNull(passwordHash, ExceptionType.PASSWORD_HASH_REQUIRED);
        this.role = MemberAssert.requireNotNull(role, ExceptionType.MEMBER_ROLE_REQUIRED);
        this.createdAt = MemberAssert.requireNotNull(createdAt, ExceptionType.MEMBER_CREATED_AT_REQUIRED);
        this.updatedAt = MemberAssert.requireNotNull(updatedAt, ExceptionType.MEMBER_UPDATED_AT_REQUIRED);
    }

    public void changePassword(PasswordHash newPasswordHash, LocalDateTime changedAt) {
        passwordHash = MemberAssert.requireNotNull(newPasswordHash, ExceptionType.NEW_PASSWORD_HASH_REQUIRED);
        updatedAt = MemberAssert.requireNotNull(changedAt, ExceptionType.PASSWORD_CHANGED_AT_REQUIRED);
    }

    public boolean isSameMember(MemberId otherMemberId) {
        return id != null && id.equals(otherMemberId);
    }

    public MemberId id() {
        return id;
    }

    public Email email() {
        return email;
    }

    public PasswordHash passwordHash() {
        return passwordHash;
    }

    public MemberRole role() {
        return role;
    }

    public LocalDateTime createdAt() {
        return createdAt;
    }

    public LocalDateTime updatedAt() {
        return updatedAt;
    }
}
