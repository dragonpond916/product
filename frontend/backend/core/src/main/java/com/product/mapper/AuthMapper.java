package com.product.mapper;

import com.product.auth.AuthToken;
import com.product.result.AuthTokensResult;
import java.time.LocalDateTime;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface AuthMapper {

    @Mapping(target = "accessToken", expression = "java(accessToken.value())")
    @Mapping(target = "accessTokenExpiresAt", expression = "java(accessToken.expiresAt())")
    @Mapping(target = "refreshToken", source = "refreshToken")
    @Mapping(target = "refreshTokenExpiresAt", source = "refreshTokenExpiresAt")
    AuthTokensResult toResult(
        AuthToken accessToken,
        String refreshToken,
        LocalDateTime refreshTokenExpiresAt
    );
}
