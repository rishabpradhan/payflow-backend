package com.presentation;

import com.application.dtos.requestDtos.UserSigninRequest;
import com.application.dtos.requestDtos.UserSignupRequest;
import com.application.usecases.UserService;
import com.common_utils.APIResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/auth")
public class UserMgmtController {

    private final UserService userService;

    @PostMapping("/signup")
    public ResponseEntity<APIResponse<Object>> createUser(@Valid @RequestBody UserSignupRequest request, Errors errors, HttpServletRequest servletRequest){
        return userService.createUser(request, errors, servletRequest);
    }

    @PostMapping("/login")
    public ResponseEntity<APIResponse<Object>> loginUser(@Valid @RequestBody UserSigninRequest request, Errors errors, HttpServletRequest servletRequest){
        return userService.loginUser(request, errors, servletRequest);
    }

    @PostMapping("/refresh")
    public ResponseEntity<APIResponse<Object>> generateRefreshToken(@CookieValue(name = "refreshToken", required = false) String refreshCookie){
        return userService.generateRefreshToken(refreshCookie);
    }

    @PostMapping("/logout")
    public ResponseEntity<APIResponse<Object>> logout(@CookieValue(name = "refreshToken")String refreshCookie, HttpServletRequest request, HttpServletResponse response){
        return userService.logout(refreshCookie, request, response);
    }

}
