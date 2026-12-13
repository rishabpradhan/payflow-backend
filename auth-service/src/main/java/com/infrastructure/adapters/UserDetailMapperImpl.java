package com.infrastructure.adapters;

import com.application.dtos.requestDtos.UserSignupRequest;
import com.application.dtos.responseDtos.UserResponseDto;
import com.infrastructure.entity.UserDetail;
import org.springframework.stereotype.Component;

@Component
public class UserDetailMapperImpl{
    // custom napper

    public UserDetail toUserDetail(UserSignupRequest request){
        if(request == null){
            return null;
        }

        UserDetail userDetail = new UserDetail();
        userDetail.setFirstName(request.getFirstName());
        userDetail.setMiddleName(request.getMiddleName());
        userDetail.setLastName(request.getLastName());
        userDetail.setAddressLine1(request.getAddressLine1());
        userDetail.setAddressLine2(request.getAddressLine2());
        userDetail.setEmail(request.getEmail());
        userDetail.setPhoneNumber1(request.getPhoneNumber1());
        userDetail.setPhoneNumber2(request.getPhoneNumber2());

        return userDetail;
    }

    public UserResponseDto toDto(UserDetail userDetail){
        if(userDetail == null){
            return null;
        }
        UserResponseDto dto = new UserResponseDto();
        dto.setFirstName(userDetail.getFirstName());
        dto.setMiddleName(userDetail.getMiddleName());
        dto.setLastName(userDetail.getLastName());
        dto.setAddressLine1(userDetail.getAddressLine1());
        dto.setAddressLine2(userDetail.getAddressLine2());
        dto.setEmail(userDetail.getEmail());
        dto.setPhoneNumber1(userDetail.getPhoneNumber1());
        dto.setPhoneNumber2(userDetail.getPhoneNumber2());

        return dto;
    }
}
