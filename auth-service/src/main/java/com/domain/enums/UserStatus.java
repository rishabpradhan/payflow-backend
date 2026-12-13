package com.domain.enums;

import lombok.Getter;

@Getter
public enum UserStatus {

    SUCCESS("SUCCESS", "success"),
    LOCKED("LOCKED","locked"),
    INVALID_CREDENTIALS("INVALID_CREDENTIALS", "invalid_credentials");

    private  final String code;
    private  final String name;

    UserStatus(String code, String name){
        this.code = code;
        this.name = name;
    }
}
