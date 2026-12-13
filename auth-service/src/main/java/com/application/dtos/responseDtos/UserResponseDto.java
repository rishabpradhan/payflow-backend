package com.application.dtos.responseDtos;

import com.domain.enums.Status;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserResponseDto {

    private String firstName;
    private String middleName;
    private String lastName;
    private String addressLine1;
    private String addressLine2;
    private String email;
    private String phoneNumber1;
    private String phoneNumber2;
    private Status status;
    private boolean mfaEnabled;

}
