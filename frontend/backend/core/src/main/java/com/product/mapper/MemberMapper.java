package com.product.mapper;

import com.product.dto.response.MemberResponse;
import com.product.member.Member;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface MemberMapper {

    @Mapping(target = "memberId", expression = "java(member.id() == null ? null : member.id().value())")
    @Mapping(target = "email", expression = "java(member.email().value())")
    @Mapping(target = "role", expression = "java(member.role().name())")
    @Mapping(target = "createdAt", expression = "java(member.createdAt())")
    MemberResponse toResponse(Member member);
}
