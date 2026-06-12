package com.product.service;

import com.product.dto.request.LogoutRequest;
import com.product.dto.response.LogoutResponse;

public interface LogoutUseCase {

    LogoutResponse logout(LogoutRequest request);
}
