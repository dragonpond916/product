package com.product.service;

import com.product.dto.request.SignUpRequest;
import com.product.dto.response.MemberResponse;

public interface SignUpUseCase {

    MemberResponse signUp(SignUpRequest request);
}
