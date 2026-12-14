package com.petproject.logistics_shield.service;

import com.petproject.logistics_shield.exception.WarehouseNotFoundException;
import com.petproject.logistics_shield.persistence.entity.Warehouse;
import com.petproject.logistics_shield.persistence.repository.WarehouseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class WarehouseService {

    private final WarehouseRepository warehouseRepository;

    public List<Warehouse> findAll() {
        List<Warehouse> warehouses = warehouseRepository.findAll();
        return warehouses;
    }

    public Warehouse findById(UUID id) {
        return warehouseRepository.findById(id)
                .orElseThrow(() -> new WarehouseNotFoundException(id));
    }
}
