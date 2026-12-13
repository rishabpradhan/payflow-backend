package com.domain.enums;

import lombok.Getter;

@Getter
public enum Roles {


    USER("USER", "user"),
    ADMIN("ADMIN", "admin"),
    MAKER("MAKER", "maker"),
    CHECKER("CHECKER", "checker");

    private  final String code;
    private  final String name;

    Roles(String code, String name){
        this.code = code;
        this.name = name;
    }

}
