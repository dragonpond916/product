package com.product.display.controller;

import com.product.display.dto.request.LoginRequest;
import com.product.display.dto.request.SignUpRequest;
import com.product.display.dto.response.AuthTokensResponse;
import com.product.display.dto.response.LogoutResponse;
import com.product.display.dto.response.MemberResponse;
import com.product.display.service.DisplayAuthApiService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import java.util.Objects;
import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class DisplayAuthController {

    private final DisplayAuthApiService displayAuthApiService;

    public DisplayAuthController(DisplayAuthApiService displayAuthApiService) {
        this.displayAuthApiService = Objects.requireNonNull(displayAuthApiService, "displayAuthApiService must not be null");
    }

    @PostMapping("/signup")
    public MemberResponse signUp(@Valid @RequestBody SignUpRequest request) {
        return displayAuthApiService.signUp(request);
    }

    @PostMapping("/login")
    public AuthTokensResponse login(@Valid @RequestBody LoginRequest request) {
        return displayAuthApiService.login(request);
    }

    @PostMapping("/reissue")
    public AuthTokensResponse reissue() {
        return displayAuthApiService.reissue();
    }

    @PostMapping("/logout")
    @SecurityRequirement(name = "bearerAuth")
    public LogoutResponse logout(
        @RequestHeader(name = HttpHeaders.AUTHORIZATION, required = false) String authorizationHeader
    ) {
        return displayAuthApiService.logout(authorizationHeader);
    }
}
