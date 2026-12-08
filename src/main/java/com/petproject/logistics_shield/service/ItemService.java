package com.petproject.logistics_shield.service;

import com.petproject.logistics_shield.exception.ItemNotFoundException;
import com.petproject.logistics_shield.persistence.entity.Item;
import com.petproject.logistics_shield.persistence.repository.ItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ItemService {

    private final ItemRepository itemRepository;

    private final JsonMapper jsonMapper; // for patch


    public Item save(Item item) {
        return itemRepository.save(item);
    }

    public List<Item> findAll() {
        return itemRepository.findAll();
    }

    public Item findById(UUID id) {
        return itemRepository.findById(id)
                .orElseThrow(() -> new ItemNotFoundException(id));
    }

    public void delete(UUID id) {
        Item delItem = findById(id);
        itemRepository.delete(delItem);
    }

    public Item put(UUID id, Item item) {
        findById(id);//trying catch exception

        item.setId(id); //saved from changing Id in DB
        return save(item); //saving
    }

    public Item patch(UUID id, Map<String, Object> patchPayload) {

        Item tempItem = findById(id);

        if (patchPayload.containsKey("id")) { //check if user want change id
            throw new RuntimeException("Item id is not allowed in request body - " + id);
        }

        Item patchItem = jsonMapper.updateValue(tempItem, patchPayload);

        Item dbItem = itemRepository.save(patchItem);
        return dbItem;
    }


}




