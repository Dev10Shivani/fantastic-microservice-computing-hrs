package com.hrs.hotel.service.exceptions;

public class ResouceNotFoundException extends RuntimeException{
    public ResouceNotFoundException(String msg){
        super(msg);
    }
}
