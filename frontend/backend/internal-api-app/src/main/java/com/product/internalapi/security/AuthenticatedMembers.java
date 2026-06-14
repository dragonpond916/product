package com.product.internalapi.security;

import java.util.Objects;

public final class AuthenticatedMembers {

    private AuthenticatedMembers() {
    }

    public static Long requireMemberId(InternalUserPrincipal principal) {
        if (principal == null || principal.memberId() == null) {
            throw InternalApiAuthException.accessTokenRequired();
        }

        return principal.memberId();
    }

    public static void requireSameMember(Long targetMemberId, InternalUserPrincipal principal) {
        Long authenticatedMemberId = requireMemberId(principal);
        if (!Objects.equals(targetMemberId, authenticatedMemberId)) {
            throw InternalApiAuthException.forbiddenMemberAccess();
        }
    }
}
