package com.product.service;

import com.product.command.ReissueTokenCommand;
import com.product.result.AuthTokensResult;

public interface ReissueTokenUseCase {

    AuthTokensResult reissue(ReissueTokenCommand request);
}
