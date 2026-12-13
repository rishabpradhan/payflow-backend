package com.domain.model;

import com.domain.exceptions.WeakPasswordException;

public class PasswordPolicy {

    private static final int MIN_LENGTH = 8;

    private PasswordPolicy(){}

    public static void validatePassword(String rawPassword){
        if(rawPassword == null || rawPassword.isEmpty()){
            throw new WeakPasswordException("Password must of at least " + MIN_LENGTH + "characters");
        }
        // check for one uppercase , one lower case and one digit

        boolean upperCase = false, lowerCase = false , isDigit = false;
        for(char c : rawPassword.toCharArray()){
            if(Character.isUpperCase(c)) upperCase = true;
            else if(Character.isLowerCase(c)) lowerCase = true;
            else if(Character.isDigit(c)) isDigit= true;
        }
        if(!upperCase) throw new WeakPasswordException("Password must have at least one capital letter");
        if(!lowerCase) throw new WeakPasswordException("Password must have at least one small letter");
        if(!isDigit) throw new WeakPasswordException("Password must one digit");
    }
}
