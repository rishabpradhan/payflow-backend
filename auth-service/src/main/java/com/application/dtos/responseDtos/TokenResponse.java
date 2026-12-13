package com.application.dtos.responseDtos;

public record TokenResponse(
        String accessToken,
        String refreshToken
) {
}
