package com.product.service;

import com.product.command.LoginCommand;
import com.product.result.AuthTokensResult;

public interface LoginUseCase {

    AuthTokensResult login(LoginCommand request);
}
