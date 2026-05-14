package com.leanquiz.modules.economy.useritem;

import java.util.List;
import java.util.UUID;

import com.leanquiz.modules.economy.economymanager.dtos.OpenedChestResultResponse;
import com.leanquiz.modules.economy.useritem.dtos.CreateUserItemRequest;
import com.leanquiz.modules.economy.useritem.dtos.DetailUserItemResponse;
import com.leanquiz.modules.economy.useritem.dtos.UseItemRequest;

public interface UserItemService {

    DetailUserItemResponse addOneItemToUser(UUID userId, CreateUserItemRequest createUserItemRequest);

    List<DetailUserItemResponse> addMultipleItemsToUser(
            UUID userId, OpenedChestResultResponse openedChestResultResponse);

    DetailUserItemResponse updateUserItemQuantity(UUID userId, UseItemRequest useItemRequest);
}
