package com.petproject.logistics_shield.controller;

import com.petproject.logistics_shield.persistence.entity.Item;
import com.petproject.logistics_shield.service.ItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;


@RestController
@RequestMapping("/api/items")
@RequiredArgsConstructor
public class ItemController {

    private final ItemService itemService; //service injection

    @GetMapping()
    public List<Item> findAll() {
        return itemService.findAll();
    }

    @GetMapping("/{id}")
    public Item findById(@PathVariable UUID id){
        return itemService.findById(id);
    }

    @PostMapping
    public ResponseEntity<Item> saveItem(@RequestBody Item item) {
        Item savedItem = itemService.saveItem(item);
        return new ResponseEntity<>(savedItem, HttpStatus.CREATED); //HTTP status code
    }

    @PutMapping("/{id}")
    public Item replaceItem(@PathVariable UUID id,
                            @RequestBody Item item){
        return itemService.replaceItem(id, item);
    }

    @PatchMapping("/{id}")
    public Item updateItem(@PathVariable UUID id,
                          @RequestBody Map<String, Object> patchPayload){
        return itemService.updateItem(id, patchPayload);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteItem(@PathVariable UUID id){
        itemService.deleteItem(id);
    }
}











