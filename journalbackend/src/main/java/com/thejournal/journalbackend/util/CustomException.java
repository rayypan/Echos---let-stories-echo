package com.thejournal.journalbackend.util;

public class CustomException extends RuntimeException {

    int statusCode;

    public CustomException(int statusCode,String message){
        super(message);
        this.statusCode = statusCode;

    }

    public int getStatusCode(){
        return statusCode;
    }
    
}
