package com.product.internalapi.mapper;

import com.product.command.LoginCommand;
import com.product.command.LogoutCommand;
import com.product.command.ReissueTokenCommand;
import com.product.command.SignUpCommand;
import com.product.internalapi.dto.request.LoginRequest;
import com.product.internalapi.dto.request.LogoutRequest;
import com.product.internalapi.dto.request.ReissueTokenRequest;
import com.product.internalapi.dto.request.SignUpRequest;
import com.product.internalapi.dto.response.AuthTokensResponse;
import com.product.internalapi.dto.response.LogoutResponse;
import com.product.internalapi.dto.response.MemberResponse;
import com.product.result.AuthTokensResult;
import com.product.result.LogoutResult;
import com.product.result.MemberResult;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface InternalAuthApiMapper {

    SignUpCommand toCommand(SignUpRequest request);

    LoginCommand toCommand(LoginRequest request);

    ReissueTokenCommand toCommand(ReissueTokenRequest request);

    default LogoutCommand toCommand(Long memberId, LogoutRequest request) {
        return new LogoutCommand(memberId, request.refreshToken());
    }

    MemberResponse toResponse(MemberResult result);

    AuthTokensResponse toResponse(AuthTokensResult result);

    LogoutResponse toResponse(LogoutResult result);
}
