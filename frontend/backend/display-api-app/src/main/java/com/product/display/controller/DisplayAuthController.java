package com.product.display.controller;

import com.product.display.auth.DisplayAuthResult;
import com.product.display.auth.RefreshTokenCookieManager;
import com.product.display.dto.request.LoginRequest;
import com.product.display.dto.request.SignUpRequest;
import com.product.display.dto.response.AuthTokensResponse;
import com.product.display.dto.response.LogoutResponse;
import com.product.display.dto.response.MemberResponse;
import com.product.display.service.DisplayAuthApiService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import java.util.Objects;
import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class DisplayAuthController {

    private static final String REFRESH_TOKEN_COOKIE_NAME = "refreshToken";

    private final DisplayAuthApiService displayAuthApiService;
    private final RefreshTokenCookieManager refreshTokenCookieManager;

    public DisplayAuthController(
        DisplayAuthApiService displayAuthApiService,
        RefreshTokenCookieManager refreshTokenCookieManager
    ) {
        this.displayAuthApiService = Objects.requireNonNull(displayAuthApiService, "displayAuthApiService must not be null");
        this.refreshTokenCookieManager = Objects.requireNonNull(refreshTokenCookieManager, "refreshTokenCookieManager must not be null");
    }

    @PostMapping("/signup")
    public MemberResponse signUp(@Valid @RequestBody SignUpRequest request) {
        return displayAuthApiService.signUp(request);
    }

    @PostMapping("/login")
    public AuthTokensResponse login(
        @Valid @RequestBody LoginRequest request,
        HttpServletResponse response
    ) {
        DisplayAuthResult result = displayAuthApiService.login(request);
        refreshTokenCookieManager.add(response, result.refreshToken());
        return result.response();
    }

    @PostMapping("/reissue")
    public AuthTokensResponse reissue(
        @CookieValue(name = REFRESH_TOKEN_COOKIE_NAME, required = false) String refreshToken,
        HttpServletResponse response
    ) {
        DisplayAuthResult result = displayAuthApiService.reissue(refreshToken);
        refreshTokenCookieManager.add(response, result.refreshToken());
        return result.response();
    }

    @PostMapping("/logout")
    @SecurityRequirement(name = "bearerAuth")
    public LogoutResponse logout(
        @RequestHeader(name = HttpHeaders.AUTHORIZATION, required = false) String authorizationHeader,
        @CookieValue(name = REFRESH_TOKEN_COOKIE_NAME, required = false) String refreshToken,
        HttpServletResponse response
    ) {
        LogoutResponse logoutResponse = displayAuthApiService.logout(authorizationHeader, refreshToken);
        refreshTokenCookieManager.expire(response);
        return logoutResponse;
    }
}
