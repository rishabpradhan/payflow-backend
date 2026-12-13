package com.infrastructure.adapters;

import com.application.dtos.requestDtos.UserSignupRequest;
import com.application.dtos.responseDtos.UserResponseDto;
import com.infrastructure.entity.UserDetail;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserDetailsMapper {

    @Mapping(target = "hashedPassword", ignore = true)
    @Mapping(target = "mfaEnabled", ignore = true)
    @Mapping(target = "status", ignore = true)
    UserDetail toUserDetail(UserSignupRequest userSignupRequest);

    UserResponseDto toDto(UserDetail userDetail);


}
