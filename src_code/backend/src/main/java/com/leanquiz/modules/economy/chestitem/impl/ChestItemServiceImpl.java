package com.leanquiz.modules.economy.chestitem.impl;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.leanquiz.common.exception.AppException;
import com.leanquiz.common.exception.ErrorCode;
import com.leanquiz.modules.economy.chest.Chest;
import com.leanquiz.modules.economy.chest.ChestRepository;
import com.leanquiz.modules.economy.chestitem.ChestItem;
import com.leanquiz.modules.economy.chestitem.ChestItemMapper;
import com.leanquiz.modules.economy.chestitem.ChestItemRepository;
import com.leanquiz.modules.economy.chestitem.ChestItemService;
import com.leanquiz.modules.economy.chestitem.dtos.CreateChestItemRequest;
import com.leanquiz.modules.economy.chestitem.dtos.DetailChestItemResponse;
import com.leanquiz.modules.economy.chestitem.dtos.UpdateChestItemRequest;
import com.leanquiz.modules.economy.item.Item;
import com.leanquiz.modules.economy.item.ItemRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ChestItemServiceImpl implements ChestItemService {

    private final ChestItemRepository chestItemRepository;
    private final ChestRepository chestRepository;
    private final ItemRepository itemRepository;
    private final ChestItemMapper chestItemMapper;

    @Override
    public DetailChestItemResponse getOneChestItem(UUID chestItemId) {
        ChestItem chestItem = chestItemRepository
                .findChestItemWithDetail(chestItemId)
                .orElseThrow(() -> new AppException(ErrorCode.CHEST_ITEM_NOT_FOUND));

        return chestItemMapper.toDetailResponseDto(chestItem);
    }

    @Override
    public DetailChestItemResponse addOneItemToChest(UUID chestId, CreateChestItemRequest createChestItemRequest) {
        ChestItem chestItem = chestItemMapper.toEntity(createChestItemRequest);

        if (!chestRepository.existsById(chestId)) {
            throw new AppException(ErrorCode.CHEST_NOT_FOUND);
        }

        if (!itemRepository.existsById(createChestItemRequest.getItemId())) {
            throw new AppException(ErrorCode.ITEM_NOT_FOUND);
        }

        chestItem.setChest(Chest.builder().id(chestId).build());
        chestItem.setItem(Item.builder().id(createChestItemRequest.getItemId()).build());

        chestItemRepository.save(chestItem);
        return chestItemMapper.toDetailResponseDto(chestItem);
    }

    @Override
    public DetailChestItemResponse updateOneChestItem(
            UUID chestId, UUID chestItemId, UpdateChestItemRequest updateChestItemRequest) {
        ChestItem chestItem = chestItemRepository
                .findById(chestItemId)
                .orElseThrow(() -> new AppException(ErrorCode.CHEST_ITEM_NOT_FOUND));

        if (!chestItem.getChest().getId().equals(chestId)) {
            throw new AppException(ErrorCode.CHEST_ITEM_NOT_FOUND);
        }

        chestItemMapper.updateEntityFromDto(updateChestItemRequest, chestItem);
        chestItemRepository.save(chestItem);

        return chestItemMapper.toDetailResponseDto(chestItem);
    }

    @Override
    public void deleteOneItemFromChest(UUID chestId, UUID chestItemId) {
        ChestItem chestItem = chestItemRepository
                .findById(chestItemId)
                .orElseThrow(() -> new AppException(ErrorCode.CHEST_ITEM_NOT_FOUND));

        if (!chestItem.getChest().getId().equals(chestId)) {
            throw new AppException(ErrorCode.CHEST_ITEM_NOT_FOUND);
        }

        chestItemRepository.deleteById(chestItemId);
    }
}
