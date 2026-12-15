package com.petproject.logistics_shield.controller;

import com.petproject.logistics_shield.persistence.entity.Warehouse;
import com.petproject.logistics_shield.service.WarehouseService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/warehouses")
@RequiredArgsConstructor
public class WarehouseController {

    private final WarehouseService warehouseService;

    @GetMapping
    public List<Warehouse> findAll(){
        return warehouseService.findAll();
    }

    @GetMapping("/{id}")
    public Warehouse findById(@PathVariable UUID id){
        return warehouseService.findById(id);
    }

    @PostMapping
    public void createWarehouse(@RequestBody Warehouse warehouse){
        warehouseService.createWarehouse(warehouse);
    }

    @PutMapping("/{id}")
    public Warehouse replaceWarehouse(@PathVariable UUID id,
                                @RequestBody Warehouse warehouse){
        return warehouseService.replaceWarehouse(warehouse, id);
    }

    @PatchMapping("/{id}")
    public Warehouse patchWarehouse(@PathVariable UUID id,
                                  @RequestBody Map<String, Object> patchPayload){
        return warehouseService.patchWarehouse(patchPayload, id);
    }

    @DeleteMapping("/{id}")
    public void deleteWarehouse(@PathVariable UUID id){
        warehouseService.deleteWarehouse(id);
    }
}
















