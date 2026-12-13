package com.application.usecases;

import com.application.dtos.requestDtos.UserSigninRequest;
import com.application.dtos.requestDtos.UserSignupRequest;
import com.common_utils.APIResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;

public interface UserService {

    public ResponseEntity<APIResponse<Object>> createUser(UserSignupRequest request, Errors errors, HttpServletRequest servletRequest);

    public ResponseEntity<APIResponse<Object>> loginUser(UserSigninRequest request, Errors errors, HttpServletRequest servletRequest);

    public ResponseEntity<APIResponse<Object>> generateRefreshToken(String refreshCookie);

    public ResponseEntity<APIResponse<Object>> logout(String refreshCookie, HttpServletRequest request, HttpServletResponse response);
}
