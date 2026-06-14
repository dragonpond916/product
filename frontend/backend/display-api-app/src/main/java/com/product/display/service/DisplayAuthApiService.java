package com.product.display.service;

import com.product.display.dto.request.LoginRequest;
import com.product.display.dto.request.SignUpRequest;
import com.product.display.dto.response.AuthTokensResponse;
import com.product.display.dto.response.LogoutResponse;
import com.product.display.dto.response.MemberResponse;
import com.product.display.exception.DisplayApiPendingException;
import org.springframework.stereotype.Service;

@Service
public class DisplayAuthApiService {

    public MemberResponse signUp(SignUpRequest request) {
        throw new DisplayApiPendingException("display auth signup is not connected yet");
    }

    public AuthTokensResponse login(LoginRequest request) {
        throw new DisplayApiPendingException("display auth login is not connected yet");
    }

    public AuthTokensResponse reissue() {
        throw new DisplayApiPendingException("display auth reissue is not connected yet");
    }

    public LogoutResponse logout(String authorizationHeader) {
        throw new DisplayApiPendingException("display auth logout is not connected yet");
    }
}
