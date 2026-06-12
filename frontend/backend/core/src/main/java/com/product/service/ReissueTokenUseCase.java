package com.product.service;

import com.product.dto.request.ReissueTokenRequest;
import com.product.dto.response.AuthTokensResponse;

public interface ReissueTokenUseCase {

    AuthTokensResponse reissue(ReissueTokenRequest request);
}
