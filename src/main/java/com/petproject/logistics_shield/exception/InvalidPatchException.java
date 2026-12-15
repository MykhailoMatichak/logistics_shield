package com.petproject.logistics_shield.exception;

import java.util.UUID;

public class InvalidPatchException extends RuntimeException{
    public InvalidPatchException(String message){
        super(message);
    }
}
