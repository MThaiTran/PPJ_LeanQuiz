package com.leanquiz.modules.economy.Item;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.leanquiz.modules.economy.Item.dtos.CreateItemRequest;
import com.leanquiz.modules.economy.Item.dtos.UpdateItemRequest;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ItemService {

    private final ItemRepository itemRepository;
    //    private final ItemMapper itemMapper;

    public Item createItem(CreateItemRequest createItemRequest) {
        return itemRepository.save(this.toItem(createItemRequest));
    }

    public Item getItem(UUID id) {
        Item tempItem = itemRepository.findById(id).orElseThrow(() -> new RuntimeException("Item not found"));
        return tempItem;
    }

    public List<Item> getItems() {
        return itemRepository.findAll();
    }

    public Item updateItem(UUID id, UpdateItemRequest updateItemRequest) {
        Item currentItem = itemRepository.findById(id).orElseThrow(() -> new RuntimeException("Item not found"));
        return itemRepository.save(this.updateItemFromRequest(currentItem, updateItemRequest));
    }

    public void deleteItem(UUID id) {
        itemRepository.deleteById(id);
    }

    public Item toItem(CreateItemRequest request) {
        return Item.builder()
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .imageUrl(request.getImageUrl())
                .tier(request.getTier())
                .itemTypeId(request.getItemTypeId())
                .build();
    }

    public Item updateItemFromRequest(Item currentItem, UpdateItemRequest request) {

        if (request.getName() != null) {
            currentItem.setName(request.getName());
        }

        if (request.getDescription() != null) {
            currentItem.setDescription(request.getDescription());
        }

        if (request.getImageUrl() != null) {
            currentItem.setImageUrl(request.getImageUrl());
        }

        if (request.getItemTypeId() != null) {
            currentItem.setItemTypeId(request.getItemTypeId());
        }

        currentItem.setPrice(request.getPrice());

        currentItem.setTier(request.getTier());

        return currentItem;
    }
}
