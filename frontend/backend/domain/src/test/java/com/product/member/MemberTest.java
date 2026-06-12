package com.product.member;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

class MemberTest {

    @Test
    void registerMemberWithUserRole() {
        LocalDateTime now = LocalDateTime.of(2026, 6, 12, 10, 0);

        Member member = Member.register(
            new Email("USER@PRODUCT.TEST"),
            new PasswordHash("{bcrypt}hash"),
            now
        );

        assertThat(member.id()).isNull();
        assertThat(member.email().value()).isEqualTo("user@product.test");
        assertThat(member.role()).isEqualTo(MemberRole.USER);
        assertThat(member.createdAt()).isEqualTo(now);
        assertThat(member.updatedAt()).isEqualTo(now);
    }

    @Test
    void rejectInvalidEmail() {
        assertThatThrownBy(() -> new Email("not-email"))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void validatePasswordPolicy() {
        assertThat(PasswordPolicy.isValid("Password1!")).isTrue();
        assertThat(PasswordPolicy.isValid("password")).isFalse();
        assertThat(PasswordPolicy.isValid("password1")).isFalse();
        assertThat(PasswordPolicy.isValid("password!")).isFalse();
    }
}
