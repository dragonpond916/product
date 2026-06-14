package com.product.display.service;

import com.product.clienthttp.InternalApiClient;
import com.product.clienthttp.dto.request.InternalLoginRequest;
import com.product.clienthttp.dto.request.InternalLogoutRequest;
import com.product.clienthttp.dto.request.InternalReissueTokenRequest;
import com.product.clienthttp.dto.request.InternalSignUpRequest;
import com.product.clienthttp.dto.response.InternalAuthTokensResponse;
import com.product.clienthttp.dto.response.InternalLogoutResponse;
import com.product.clienthttp.dto.response.InternalMemberResponse;
import com.product.display.auth.AuthorizationHeaderResolver;
import com.product.display.auth.DisplayAuthResult;
import com.product.display.dto.request.LoginRequest;
import com.product.display.dto.request.SignUpRequest;
import com.product.display.dto.response.AuthTokensResponse;
import com.product.display.dto.response.LogoutResponse;
import com.product.display.dto.response.MemberResponse;
import com.product.display.exception.DisplayApiAuthException;
import java.util.Objects;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class DisplayAuthApiService {

    private final InternalApiClient internalApiClient;
    private final AuthorizationHeaderResolver authorizationHeaderResolver;

    public DisplayAuthApiService(
        InternalApiClient internalApiClient,
        AuthorizationHeaderResolver authorizationHeaderResolver
    ) {
        this.internalApiClient = Objects.requireNonNull(internalApiClient, "internalApiClient must not be null");
        this.authorizationHeaderResolver = Objects.requireNonNull(authorizationHeaderResolver, "authorizationHeaderResolver must not be null");
    }

    public MemberResponse signUp(SignUpRequest request) {
        InternalMemberResponse response = internalApiClient.signUp(
            new InternalSignUpRequest(request.email(), request.password())
        );

        return new MemberResponse(
            response.memberId(),
            response.email(),
            response.role(),
            response.createdAt()
        );
    }

    public DisplayAuthResult login(LoginRequest request) {
        InternalAuthTokensResponse response = internalApiClient.login(
            new InternalLoginRequest(request.email(), request.password())
        );

        return toAuthResult(response);
    }

    public DisplayAuthResult reissue(String refreshToken) {
        InternalAuthTokensResponse response = internalApiClient.reissue(
            new InternalReissueTokenRequest(requireRefreshToken(refreshToken))
        );

        return toAuthResult(response);
    }

    public LogoutResponse logout(String authorizationHeader, String refreshToken) {
        String resolvedAuthorizationHeader = authorizationHeaderResolver.requireAuthorizationHeader(authorizationHeader);
        InternalLogoutResponse response = internalApiClient.logout(
            resolvedAuthorizationHeader,
            new InternalLogoutRequest(requireRefreshToken(refreshToken))
        );

        return new LogoutResponse(response.success());
    }

    private DisplayAuthResult toAuthResult(InternalAuthTokensResponse response) {
        return new DisplayAuthResult(
            new AuthTokensResponse(
                response.accessToken(),
                response.accessTokenExpiresAt()
            ),
            response.refreshToken()
        );
    }

    private String requireRefreshToken(String refreshToken) {
        if (!StringUtils.hasText(refreshToken)) {
            throw DisplayApiAuthException.refreshTokenRequired();
        }

        return refreshToken;
    }
}
