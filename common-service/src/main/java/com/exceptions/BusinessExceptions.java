package com.exceptions;

public class BusinessExceptions {


    public static class GeneralException extends RuntimeException{
            public GeneralException(String message){
                super(message);
            }
    }
}
