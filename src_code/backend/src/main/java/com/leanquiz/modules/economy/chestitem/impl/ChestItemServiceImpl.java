package com.leanquiz.modules.economy.chestitem.impl;

import java.util.*;

import jakarta.transaction.Transactional;

import org.springframework.stereotype.Service;

import com.leanquiz.common.exception.AppException;
import com.leanquiz.common.exception.ErrorCode;
import com.leanquiz.modules.economy.chest.Chest;
import com.leanquiz.modules.economy.chest.ChestRepository;
import com.leanquiz.modules.economy.chestitem.ChestItem;
import com.leanquiz.modules.economy.chestitem.ChestItemMapper;
import com.leanquiz.modules.economy.chestitem.ChestItemRepository;
import com.leanquiz.modules.economy.chestitem.ChestItemService;
import com.leanquiz.modules.economy.chestitem.dtos.HandleChestItemRequest;
import com.leanquiz.modules.economy.item.Item;
import com.leanquiz.modules.economy.item.ItemRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ChestItemServiceImpl implements ChestItemService {

    private final ChestItemRepository chestItemRepository;
    private final ItemRepository itemRepository;
    private final ChestItemMapper chestItemMapper;
    private final ChestRepository chestRepository;

    @Transactional
    public List<ChestItem> addMultipleChestItems(UUID chestId, List<HandleChestItemRequest> requestList) {
        Chest chest = getChest(chestId);
        validateItemsExist(requestList);

        Map<UUID, ChestItem> existingItemsMap = getChestItemsMap(chestId);
        List<ChestItem> itemsToSave = new ArrayList<>();

        for (HandleChestItemRequest req : requestList) {
            if (!existingItemsMap.containsKey(req.getItemId())) {
                ChestItem newChestItem = chestItemMapper.toEntity(req);
                newChestItem.setChest(chest);
                newChestItem.setItem(Item.builder().id(req.getItemId()).build());
                itemsToSave.add(newChestItem);
            } else {
                // Already exists, skip and continue to next item
            }
        }
        return chestItemRepository.saveAll(itemsToSave);
    }

    @Transactional
    public List<ChestItem> updateMultipleChestItems(UUID chestId, List<HandleChestItemRequest> requestList) {
        Chest chest = getChest(chestId);
        validateItemsExist(requestList);
        Map<UUID, ChestItem> existingItemsMap = getChestItemsMap(chestId);

        List<ChestItem> itemsToSave = new ArrayList<>();

        for (HandleChestItemRequest req : requestList) {
            if (existingItemsMap.containsKey(req.getItemId())) {
                ChestItem chestItemToUpdate = existingItemsMap.get(req.getItemId());
                chestItemMapper.updateEntityFromDto(req, chestItemToUpdate);
                itemsToSave.add(chestItemToUpdate);
            } else {
                ChestItem chestItemToAdd = chestItemMapper.toEntity(req);
                chestItemToAdd.setChest(chest);
                chestItemToAdd.setItem(Item.builder().id(req.getItemId()).build());
                itemsToSave.add(chestItemToAdd);
            }
        }
        return chestItemRepository.saveAll(itemsToSave);
    }

    @Transactional
    public void deleteMultipleChestItems(UUID chestId, List<HandleChestItemRequest> requestList) {
        Map<UUID, ChestItem> existingItemsMap = getChestItemsMap(chestId);
        List<ChestItem> itemsToDelete = new ArrayList<>();

        for (HandleChestItemRequest req : requestList) {
            if (existingItemsMap.containsKey(req.getItemId())) {
                itemsToDelete.add(existingItemsMap.get(req.getItemId()));
            }
        }

        if (!itemsToDelete.isEmpty()) chestItemRepository.deleteAll(itemsToDelete);
    }

    private void validateItemsExist(List<HandleChestItemRequest> dtos) {
        List<UUID> itemIds =
                dtos.stream().map(HandleChestItemRequest::getItemId).distinct().toList();
        long existingCount = itemRepository.countByIdIn(itemIds);
        if (existingCount != itemIds.size()) {
            throw new AppException(ErrorCode.ITEM_NOT_FOUND);
        }
    }

    // This UUID is itemId, not chestItemId
    private Map<UUID, ChestItem> getChestItemsMap(UUID chestId) {
        Map<UUID, ChestItem> chestItemsMap = new HashMap<>();
        List<ChestItem> currentItems = chestItemRepository.findByChestId(chestId);

        currentItems.forEach(item -> {
            chestItemsMap.put(item.getItem().getId(), item);
        });

        return chestItemsMap;
    }

    private Chest getChest(UUID chestId) {
        return chestRepository.findById(chestId).orElseThrow(() -> new AppException(ErrorCode.CHEST_NOT_FOUND));
    }
}
