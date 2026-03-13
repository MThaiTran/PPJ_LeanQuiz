package com.leanquiz.modules.economy.Item;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.leanquiz.common.exception.AppException;
import com.leanquiz.common.exception.ErrorCode;
import com.leanquiz.modules.economy.Item.dtos.CreateItemRequest;
import com.leanquiz.modules.economy.Item.dtos.ItemResponse;
import com.leanquiz.modules.economy.Item.dtos.UpdateItemRequest;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ItemService {

    private final ItemRepository itemRepository;
    private final ItemMapper itemMapper;

    public ItemResponse createItem(CreateItemRequest createItemRequest) {
        Item item = itemMapper.toItem(createItemRequest);

        item = itemRepository.save(item);
        return itemMapper.toItemResponse(item);
    }

    public ItemResponse getItem(UUID id) {
        Item item = itemRepository.findById(id).orElseThrow(() -> new AppException(ErrorCode.ITEM_NOT_FOUND));
        return itemMapper.toItemResponse(item);
    }

    public List<ItemResponse> getItems() {
        return itemRepository.findAll().stream().map(itemMapper::toItemResponse).toList();
    }

    public ItemResponse updateItem(UUID id, UpdateItemRequest updateItemRequest) {
        Item item = itemRepository.findById(id).orElseThrow(() -> new AppException(ErrorCode.ITEM_NOT_FOUND));

        itemMapper.updateItemFromDto(updateItemRequest, item);

        item = itemRepository.save(item);
        return itemMapper.toItemResponse(item);
    }

    public void deleteItem(UUID id) {
        itemRepository.deleteById(id);
    }
}
