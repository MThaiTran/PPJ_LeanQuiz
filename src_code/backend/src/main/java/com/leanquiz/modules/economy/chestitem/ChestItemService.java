package com.leanquiz.modules.economy.chestitem;

import java.util.UUID;

import com.leanquiz.modules.economy.chestitem.dtos.CreateChestItemRequest;
import com.leanquiz.modules.economy.chestitem.dtos.DetailChestItemResponse;
import com.leanquiz.modules.economy.chestitem.dtos.UpdateChestItemRequest;

public interface ChestItemService {

    DetailChestItemResponse getOneChestItem(UUID chestItemId);

    DetailChestItemResponse addOneItemToChest(UUID chestId, CreateChestItemRequest createChestItemRequest);

    DetailChestItemResponse updateOneChestItem(
            UUID chestId, UUID chestItemId, UpdateChestItemRequest updateChestItemRequest);

    void deleteOneItemFromChest(UUID chestId, UUID chestItemId);
}
