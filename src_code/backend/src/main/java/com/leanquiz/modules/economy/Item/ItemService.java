package com.leanquiz.modules.economy.Item;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ItemService {

    private final ItemRepository itemRepository;

    public Item createItem() {
        return null;
    }

    public Item getItem(String id) {
        Item tempItem = itemRepository.findById(id).orElseThrow(() -> new RuntimeException("Item not found"));
        return tempItem;
    }

    public List<Item> getItems() {
        return itemRepository.findAll();
    }
}
