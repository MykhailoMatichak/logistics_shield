package com.petproject.logistics_shield.inventory;

import com.petproject.logistics_shield.exception.InvalidPatchException;
import com.petproject.logistics_shield.exception.WarehouseStockNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RequiredArgsConstructor
@Service
public class WarehouseStockService {

    final private WarehouseStockRepository whStRepo;
    final private JsonMapper jsonMapper; //for patch


    public List<WarehouseStock> findAllWhSt() {
        return whStRepo.findAll();
    }

    public WarehouseStock findById(UUID id) {
        return whStRepo.findById(id)
                .orElseThrow(() -> new WarehouseStockNotFoundException(id));
    }

    @Transactional
    public WarehouseStock saveWhSt(WarehouseStock whSt) {
        return whStRepo.save(whSt);
    }

    @Transactional
    public WarehouseStock replaceWhSt(UUID id, WarehouseStock whSt) {
        findById(id); //check if exist
        whSt.setId(id); //save from changing
        return saveWhSt(whSt);
    }

    @Transactional
    public WarehouseStock updateWhSt(UUID id,
                                     Map<String, Object> patchPayload) {
        //get entity from db and check if exist
        WarehouseStock dbWhSt = findById(id);
        //validation
        if(patchPayload.containsKey("id")){
            throw new InvalidPatchException("WarehouseStock",id);
        }
        //combine and save new and old entity
        WarehouseStock newWhSt =
                jsonMapper.updateValue(dbWhSt, patchPayload);
        return whStRepo.save(newWhSt);
    }

    @Transactional
    public void deleteWhSt(UUID id) {
        WarehouseStock whSt = findById(id); //check if exist
        whStRepo.delete(whSt);
    }
}




















