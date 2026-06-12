package com.product.service;

import com.product.dto.request.LoginRequest;
import com.product.dto.response.AuthTokensResponse;

public interface LoginUseCase {

    AuthTokensResponse login(LoginRequest request);
}
