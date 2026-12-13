package com.common_utils;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.List;

@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class APIResponse<T> {
    private String code;
    private String status;
    private String message;
    private String correlationId;
    private T data;
    private List<InputFieldErrors> errors;
    private Instant timeStamp;

    public APIResponse(String code, String status, String message, T data, List<InputFieldErrors> error){
        this.code = code;
        this.status = status;
        this.message = message;
        this.data = data;
        this.timeStamp = Instant.now();
    }

    public static  <T> APIResponse<Object> apiResponse(String code, String status, String message, T data){
        return APIResponse.builder()
                .code(code)
                .status(status)
                .message(message)
                .data(data)
                .timeStamp(Instant.now())
                .build();

    }

    public static <T> APIResponse<Object> apiResponse(String code, String status, String message, T data, List<InputFieldErrors> errors){
        return APIResponse.builder()
                .code(code)
                .status(status)
                .message(message)
                .data(data)
                .errors(errors)
                .timeStamp(Instant.now())
                .build();
    }

    public static <T> APIResponse<Object> apiResponse(String code, String status, String message, T data, String correlationId){
        return APIResponse.builder()
                .code(code)
                .status(status)
                .message(message)
                .data(data)
                .correlationId(correlationId)
                .timeStamp(Instant.now())
                .build();
    }
}
