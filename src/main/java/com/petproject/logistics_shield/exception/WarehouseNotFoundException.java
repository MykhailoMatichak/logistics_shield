package com.petproject.logistics_shield.exception;


import java.util.UUID;

public class WarehouseNotFoundException extends RuntimeException{
    public WarehouseNotFoundException(UUID id){
        super("Warehouse not found with Id: "+id);
    }
}
