package com.product.internalapi.controller;

import com.product.internalapi.dto.request.LoginRequest;
import com.product.internalapi.dto.request.LogoutRequest;
import com.product.internalapi.dto.request.ReissueTokenRequest;
import com.product.internalapi.dto.request.SignUpRequest;
import com.product.internalapi.dto.response.AuthTokensResponse;
import com.product.internalapi.dto.response.LogoutResponse;
import com.product.internalapi.dto.response.MemberResponse;
import com.product.internalapi.security.AuthenticatedMembers;
import com.product.internalapi.security.InternalUserPrincipal;
import com.product.internalapi.service.InternalAuthApiService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import java.util.Objects;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/internal/auth")
@SecurityRequirement(name = "internalChannelName")
@SecurityRequirement(name = "internalChannelAuth")
public class InternalAuthController {

    private final InternalAuthApiService internalAuthApiService;

    public InternalAuthController(InternalAuthApiService internalAuthApiService) {
        this.internalAuthApiService = Objects.requireNonNull(internalAuthApiService, "internalAuthApiService must not be null");
    }

    @PostMapping("/signup")
    public MemberResponse signUp(@Valid @RequestBody SignUpRequest request) {
        return internalAuthApiService.signUp(request);
    }

    @PostMapping("/login")
    public AuthTokensResponse login(@Valid @RequestBody LoginRequest request) {
        return internalAuthApiService.login(request);
    }

    @PostMapping("/reissue")
    public AuthTokensResponse reissue(@Valid @RequestBody ReissueTokenRequest request) {
        return internalAuthApiService.reissue(request);
    }

    @PostMapping("/logout")
    @SecurityRequirement(name = "bearerAuth")
    public LogoutResponse logout(
        @AuthenticationPrincipal InternalUserPrincipal principal,
        @Valid @RequestBody LogoutRequest request
    ) {
        Long memberId = AuthenticatedMembers.requireMemberId(principal);
        return internalAuthApiService.logout(memberId, request);
    }
}
