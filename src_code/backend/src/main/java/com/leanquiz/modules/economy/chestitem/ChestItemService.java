package com.leanquiz.modules.economy.chestitem;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.leanquiz.common.base.service.BaseGenericCrudService;
import com.leanquiz.common.exception.AppException;
import com.leanquiz.common.exception.ErrorCode;
import com.leanquiz.modules.economy.chestitem.dtos.ChestItemResponse;
import com.leanquiz.modules.economy.chestitem.dtos.CreateChestItemRequest;
import com.leanquiz.modules.economy.chestitem.dtos.UpdateChestItemRequest;

@Service
public class ChestItemService
        extends BaseGenericCrudService<
                ChestItem, UUID, ChestItemResponse, CreateChestItemRequest, UpdateChestItemRequest> {
    private final ChestItemRepository chestItemRepository;

    public ChestItemService(ChestItemRepository chestItemRepository, ChestItemMapper mapper) {
        super(chestItemRepository, mapper);
        this.chestItemRepository = chestItemRepository;
    }

    @Override
    protected ErrorCode getEntityNotFoundErrorCode() {
        return ErrorCode.CHEST_ITEM_NOT_FOUND;
    }

    public List<ChestItemResponse> getAllChestItemsByChestId(UUID chestId) {
        return chestItemRepository.findByChestId(chestId).stream()
                .map(mapper::toResponseDto)
                .toList();
    }

    public ChestItemResponse addOneItemToChest(UUID chestId, CreateChestItemRequest createChestItemRequest) {
        ChestItem chestItem = mapper.toEntity(createChestItemRequest);
        chestItem.setChestId(chestId);

        chestItemRepository.save(chestItem);
        return mapper.toResponseDto(chestItem);
    }

    public ChestItemResponse updateOneChestItem(
            UUID chestId, UUID chestItemId, UpdateChestItemRequest updateChestItemRequest) {
        ChestItem chestItem = chestItemRepository
                .findById(chestItemId)
                .orElseThrow(() -> new AppException(ErrorCode.CHEST_ITEM_NOT_FOUND));

        if (!chestItem.getChestId().equals(chestId)) {
            throw new AppException(ErrorCode.CHEST_ITEM_NOT_FOUND);
        }

        mapper.updateEntityFromDto(updateChestItemRequest, chestItem);
        chestItemRepository.save(chestItem);

        return mapper.toResponseDto(chestItem);
    }

    public void deleteOneItemFromChest(UUID chestId, UUID chestItemId) {
        ChestItemResponse chestItemResponse = this.getOne(chestItemId);

        if (!chestItemResponse.getChestId().equals(chestId)) {
            throw new AppException(ErrorCode.CHEST_ITEM_NOT_FOUND);
        }

        chestItemRepository.deleteById(chestItemId);
    }
}
