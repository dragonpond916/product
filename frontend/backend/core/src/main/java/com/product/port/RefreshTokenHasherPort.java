package com.product.port;

import com.product.auth.TokenHash;

public interface RefreshTokenHasherPort {

    TokenHash hash(String refreshToken);
}
