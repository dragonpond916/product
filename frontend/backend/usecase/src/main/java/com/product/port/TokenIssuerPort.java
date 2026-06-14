package com.product.port;

import com.product.auth.AuthToken;
import com.product.member.Member;
import java.time.LocalDateTime;

public interface TokenIssuerPort {

    AuthToken issueAccessToken(Member member, LocalDateTime issuedAt);
}
