package com.application.dtos.requestDtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserSigninRequest {

    @NotBlank(message = "email is required")
    private String email;

    @NotBlank(message = "password is required")
    @Email
    @Size(max = 255)
    private String password;

}
