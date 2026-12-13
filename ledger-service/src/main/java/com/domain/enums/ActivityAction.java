package com.domain.enums;

import lombok.Getter;

@Getter
public enum ActivityAction {
    CREATE("CREATE", "create"),
    UPDATE("UPDATE", "update"),
    DELETE("DELETE", "delete"),
    READ("READ","read");

    private final String code;
    private final String name;

     ActivityAction(String code, String name){
        this.code = code;
        this.name = name;
    }
}
