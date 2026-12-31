package com.petproject.logistics_shield.inventory;


import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/warehouses/stocks")
public class WarehouseStockController {

    final private WarehouseStockService whStServ; //service

    @GetMapping
    public List<WarehouseStock> findAllWhSt(){
        return whStServ.findAllWhSt();
    }

    @GetMapping("{/id}")
    public WarehouseStock findById(@RequestParam UUID id){
        return whStServ.findById(id);
    }

    @PostMapping
    public ResponseEntity<WarehouseStock> saveWhSt(@RequestBody WarehouseStock whSt){
        WarehouseStock savedWhSt = whStServ.saveWhSt(whSt);
        return new ResponseEntity<>(savedWhSt,HttpStatus.CREATED);
    }

    @PutMapping("{/id}")
    public WarehouseStock replaceWhSt(@RequestParam UUID id,
                                      @RequestBody WarehouseStock whSt){
        return whStServ.replaceWhSt(id, whSt);
    }

    @PatchMapping("{/id}")
    public WarehouseStock updateWhSt(@RequestParam UUID id,
                                     @RequestBody Map<String, Object> patchPayload){
        return whStServ.updateWhSt(id, patchPayload);
    }

    @DeleteMapping("{/id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteWhSt(@RequestParam UUID id){
        whStServ.deleteWhSt(id);
    }

}
















