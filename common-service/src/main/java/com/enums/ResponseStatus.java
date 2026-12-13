package com.enums;

import lombok.Getter;

@Getter
public enum ResponseStatus {

    SUCCESS("success","success"),
    FAILED("failed", "failed");
    private final String code;
    private final String name;

    ResponseStatus(String code, String name){
        this.code = code;
        this.name = name;
    }
}
