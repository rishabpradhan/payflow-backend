package com.domain.service;

public interface PasswordHasher {

    String hashPassword(String rawPassword);

    Boolean matchesPassword(String rawPassword,String hashedPassword);

    /*
    check if password is weak or not

    */

    default boolean checkPasswordStrength(String hashedPassword){
        return false;
    }
}
