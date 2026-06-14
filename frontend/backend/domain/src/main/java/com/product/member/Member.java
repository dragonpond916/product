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
        this.email = Objects.requireNonNull(email, "이메일은 필수입니다.");
        this.passwordHash = Objects.requireNonNull(passwordHash, "비밀번호 해시는 필수입니다.");
        this.role = Objects.requireNonNull(role, "회원 권한은 필수입니다.");
        this.createdAt = Objects.requireNonNull(createdAt, "회원 생성일시는 필수입니다.");
        this.updatedAt = Objects.requireNonNull(updatedAt, "회원 수정일시는 필수입니다.");
    }

    public void changePassword(PasswordHash newPasswordHash, LocalDateTime changedAt) {
        passwordHash = Objects.requireNonNull(newPasswordHash, "새 비밀번호 해시는 필수입니다.");
        updatedAt = Objects.requireNonNull(changedAt, "비밀번호 변경일시는 필수입니다.");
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
