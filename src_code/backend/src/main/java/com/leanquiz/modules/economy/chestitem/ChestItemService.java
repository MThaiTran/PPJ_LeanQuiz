package com.leanquiz.modules.economy.chestitem;

import java.util.List;
import java.util.UUID;

import com.leanquiz.common.exception.AppException;
import com.leanquiz.modules.economy.chest.Chest;
import com.leanquiz.modules.economy.chest.ChestRepository;
import com.leanquiz.modules.economy.chestitem.dtos.DetailChestItemResponse;
import com.leanquiz.modules.economy.item.Item;
import com.leanquiz.modules.economy.item.ItemRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.leanquiz.common.base.service.BaseGenericCrudService;
import com.leanquiz.common.exception.ErrorCode;
import com.leanquiz.modules.economy.chestitem.dtos.CreateChestItemRequest;
import com.leanquiz.modules.economy.chestitem.dtos.UpdateChestItemRequest;

@Service
@AllArgsConstructor
public class ChestItemService {

    private final ChestItemRepository chestItemRepository;
    private final ChestRepository chestRepository;
    private final ItemRepository itemRepository;
    private final ChestItemMapper chestItemMapper;

    public DetailChestItemResponse getOneChestItem(UUID chestItemId) {
        ChestItem chestItem = chestItemRepository
                .findChestItemWithDetail(chestItemId)
                .orElseThrow(() -> new AppException(ErrorCode.CHEST_ITEM_NOT_FOUND));

        return chestItemMapper.toDetailResponseDto(chestItem);
    }

    public DetailChestItemResponse addOneItemToChest(UUID chestId, CreateChestItemRequest createChestItemRequest) {
        ChestItem chestItem = chestItemMapper.toEntity(createChestItemRequest);

        if (!chestRepository.existsById(chestId)) {
            throw new AppException(ErrorCode.CHEST_NOT_FOUND);
        }

        if(!itemRepository.existsById(createChestItemRequest.getItemId())){
            throw new AppException(ErrorCode.ITEM_NOT_FOUND);
        }

        chestItem.setChest(Chest.builder().id(chestId).build());
        chestItem.setItem(Item.builder().id(createChestItemRequest.getItemId()).build());

        chestItemRepository.save(chestItem);
        return chestItemMapper.toDetailResponseDto(chestItem);
    }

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
