package com.petproject.logistics_shield.exception;

import java.util.UUID;

public class InvalidPatchException extends RuntimeException{
    public InvalidPatchException(String message, UUID id){
        super(message + " id not allowed in request body - "+ id);
    }
}
