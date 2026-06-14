package com.product.service;

import com.product.command.LogoutCommand;
import com.product.result.LogoutResult;

public interface LogoutUseCase {

    LogoutResult logout(LogoutCommand request);
}
