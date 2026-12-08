package com.petproject.logistics_shield.controller;

import com.petproject.logistics_shield.persistence.entity.Item;
import com.petproject.logistics_shield.service.ItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.json.JsonMapper;

import java.util.*;


@RestController
@RequestMapping("/api/items")
@RequiredArgsConstructor
public class ItemController {

    private final ItemService itemService; //service injection

    @PostMapping()
    public ResponseEntity<Item> save(@RequestBody Item item) {
        Item savedItem = itemService.save(item);
        return new ResponseEntity<>(savedItem, HttpStatus.CREATED); //HTTP status code
    }

    @GetMapping()
    public List<Item> findAll() {
        return itemService.findAll();
    }

    @GetMapping("/{id}")
    public Item findById(@PathVariable UUID id){
        return itemService.findById(id);
    }

    @PutMapping("/{id}")
    public Item put(@PathVariable UUID id, @RequestBody Item item){
        return itemService.put(id, item);
    }

    @PatchMapping("/{id}")
    public Item patch(@PathVariable UUID id,
                          @RequestBody Map<String, Object> patchPayload){
        return itemService.patch(id, patchPayload);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id){
        itemService.delete(id);
    }
}











