package com.petproject.logistics_shield.exception;


import java.util.UUID;

public class ItemNotFoundException extends RuntimeException {
    public ItemNotFoundException(UUID id){
        super("Item not found with Id: "+id);
    }
}
