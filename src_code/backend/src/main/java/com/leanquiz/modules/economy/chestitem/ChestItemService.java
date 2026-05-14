package com.leanquiz.modules.economy.chestitem;

import java.util.List;
import java.util.UUID;

import com.leanquiz.modules.economy.chestitem.dtos.HandleChestItemRequest;

public interface ChestItemService {

    List<ChestItem> addMultipleChestItems(UUID chestId, List<HandleChestItemRequest> requestList);

    List<ChestItem> updateMultipleChestItems(UUID chestId, List<HandleChestItemRequest> requestList);

    void deleteMultipleChestItems(UUID chestId, List<HandleChestItemRequest> requestList);
}
