package com.domain.exceptions;

public class TokenRevocationException extends RuntimeException{

    public TokenRevocationException(String message){
        super(message);
    }
}
