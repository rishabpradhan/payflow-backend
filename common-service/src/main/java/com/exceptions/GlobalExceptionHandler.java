package com.exceptions;

import com.common_utils.APIResponse;
import com.common_utils.InputFieldErrors;
import com.enums.ResponseCode;
import com.enums.ResponseStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<APIResponse<Object>> handleValidation(MethodArgumentNotValidException ex){

        Map<String, List<InputFieldErrors>> fieldErrors = ex.getFieldErrors().stream()
                .map( e -> new InputFieldErrors(e.getField(), e.getDefaultMessage()))
                .collect(Collectors.groupingBy(InputFieldErrors::getField));

        return ResponseEntity.badRequest().body(APIResponse.apiResponse(ResponseCode.BAD_REQUEST.getCode(), ResponseStatus.FAILED.getCode(), "Invalid Parameters", fieldErrors));
    }
}
