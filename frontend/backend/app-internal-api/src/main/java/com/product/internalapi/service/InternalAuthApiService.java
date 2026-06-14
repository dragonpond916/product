package com.product.internalapi.service;

import com.product.internalapi.dto.request.LoginRequest;
import com.product.internalapi.dto.request.LogoutRequest;
import com.product.internalapi.dto.request.ReissueTokenRequest;
import com.product.internalapi.dto.request.SignUpRequest;
import com.product.internalapi.dto.response.AuthTokensResponse;
import com.product.internalapi.dto.response.LogoutResponse;
import com.product.internalapi.dto.response.MemberResponse;
import com.product.internalapi.mapper.InternalAuthApiMapper;
import com.product.service.LoginUseCase;
import com.product.service.LogoutUseCase;
import com.product.service.ReissueTokenUseCase;
import com.product.service.SignUpUseCase;
import java.util.Objects;
import org.springframework.stereotype.Service;

@Service
public class InternalAuthApiService {

    private final SignUpUseCase signUpUseCase;
    private final LoginUseCase loginUseCase;
    private final ReissueTokenUseCase reissueTokenUseCase;
    private final LogoutUseCase logoutUseCase;
    private final InternalAuthApiMapper mapper;

    public InternalAuthApiService(
        SignUpUseCase signUpUseCase,
        LoginUseCase loginUseCase,
        ReissueTokenUseCase reissueTokenUseCase,
        LogoutUseCase logoutUseCase,
        InternalAuthApiMapper mapper
    ) {
        this.signUpUseCase = Objects.requireNonNull(signUpUseCase, "signUpUseCase must not be null");
        this.loginUseCase = Objects.requireNonNull(loginUseCase, "loginUseCase must not be null");
        this.reissueTokenUseCase = Objects.requireNonNull(reissueTokenUseCase, "reissueTokenUseCase must not be null");
        this.logoutUseCase = Objects.requireNonNull(logoutUseCase, "logoutUseCase must not be null");
        this.mapper = Objects.requireNonNull(mapper, "mapper must not be null");
    }

    public MemberResponse signUp(SignUpRequest request) {
        return mapper.toResponse(signUpUseCase.signUp(mapper.toCommand(request)));
    }

    public AuthTokensResponse login(LoginRequest request) {
        return mapper.toResponse(loginUseCase.login(mapper.toCommand(request)));
    }

    public AuthTokensResponse reissue(ReissueTokenRequest request) {
        return mapper.toResponse(reissueTokenUseCase.reissue(mapper.toCommand(request)));
    }

    public LogoutResponse logout(Long memberId, LogoutRequest request) {
        return mapper.toResponse(logoutUseCase.logout(mapper.toCommand(memberId, request)));
    }
}
