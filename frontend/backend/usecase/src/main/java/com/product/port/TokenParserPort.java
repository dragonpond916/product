package com.product.port;

public interface TokenParserPort {

    TokenPrincipal parseAccessToken(String accessToken);
}
