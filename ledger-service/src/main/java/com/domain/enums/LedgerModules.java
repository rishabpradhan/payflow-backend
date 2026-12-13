package com.domain.enums;

import lombok.Getter;

// this enums is for all modules services of pay-pal-clone
@Getter
public enum LedgerModules {

    API_GATEWAY("api-gateway", "api-gateway"),
    AUTH_SERVICE("auth-service","auth-service"),
    ACCOUNT_SERVICE("account-service", "account-service"),
    NOTIFICATION_SERVICE("notification-service", "notification-service"),
    CHARGE_SERVICE("charge-service","charge-service"),
    REPORTING_SERVICE("reporting-service", "reporting-service");

    private final String code;
    private final String name;

    LedgerModules(String code, String name){
        this.code = code;
        this.name = name;
    }

}
