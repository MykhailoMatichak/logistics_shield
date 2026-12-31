package com.petproject.logistics_shield.exception;

import java.util.UUID;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

public class WarehouseStockNotFoundException extends RuntimeException {
    public WarehouseStockNotFoundException(UUID id) {
        super("WarehouseStock not found with Id: "+id);
    }
}
