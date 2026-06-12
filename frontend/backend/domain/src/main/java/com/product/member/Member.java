package com.product.member;

import java.time.LocalDateTime;
import java.util.Objects;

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
        this.email = Objects.requireNonNull(email, "email must not be null");
        this.passwordHash = Objects.requireNonNull(passwordHash, "passwordHash must not be null");
        this.role = Objects.requireNonNull(role, "role must not be null");
        this.createdAt = Objects.requireNonNull(createdAt, "createdAt must not be null");
        this.updatedAt = Objects.requireNonNull(updatedAt, "updatedAt must not be null");
    }

    public void changePassword(PasswordHash newPasswordHash, LocalDateTime changedAt) {
        passwordHash = Objects.requireNonNull(newPasswordHash, "newPasswordHash must not be null");
        updatedAt = Objects.requireNonNull(changedAt, "changedAt must not be null");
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
