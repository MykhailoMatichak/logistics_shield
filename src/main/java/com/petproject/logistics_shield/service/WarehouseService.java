package com.petproject.logistics_shield.service;

import com.petproject.logistics_shield.exception.InvalidPatchException;
import com.petproject.logistics_shield.exception.WarehouseNotFoundException;
import com.petproject.logistics_shield.persistence.entity.Warehouse;
import com.petproject.logistics_shield.persistence.repository.WarehouseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class WarehouseService {

    private final WarehouseRepository warehouseRepository;
    private final JsonMapper jsonMapper;//for patch

    public List<Warehouse> findAll() {
         return warehouseRepository.findAll();
    }

    public Warehouse findById(UUID id) {
        return warehouseRepository.findById(id)
                .orElseThrow(() -> new WarehouseNotFoundException(id));
    }

    @Transactional
    public Warehouse saveWarehouse(Warehouse warehouse) {
        return warehouseRepository.save(warehouse);
    }

    @Transactional
    public Warehouse replaceWarehouse(Warehouse warehouse, UUID id) {
        findById(id);//check if id exist
        warehouse.setId(id);//for security save id from original entity
        return saveWarehouse(warehouse);
    }

    @Transactional
    public Warehouse updateWarehouse(Map<String, Object> patchPayload, UUID id) {

        Warehouse warehouse = findById(id);
        //validation
        if(patchPayload.containsKey("id")){
            throw new InvalidPatchException("Warehouse id not allowed in request body - " + id);
        }
        Warehouse dbWarehouse =
                jsonMapper.updateValue(warehouse, patchPayload);

        return warehouseRepository.save(dbWarehouse);
    }

    @Transactional
    public void deleteWarehouse(UUID id) {
        Warehouse warehouse = findById(id);
        warehouseRepository.delete(warehouse);
    }
}















