package com.leanquiz.modules.economy.useritem.impl;

import java.util.*;

import org.springframework.stereotype.Service;

import com.leanquiz.common.exception.AppException;
import com.leanquiz.common.exception.ErrorCode;
import com.leanquiz.modules.economy.economymanager.dtos.OpenedChestResultResponse;
import com.leanquiz.modules.economy.item.Item;
import com.leanquiz.modules.economy.useritem.UserItem;
import com.leanquiz.modules.economy.useritem.UserItemMapper;
import com.leanquiz.modules.economy.useritem.UserItemRepository;
import com.leanquiz.modules.economy.useritem.UserItemService;
import com.leanquiz.modules.economy.useritem.dtos.CreateUserItemRequest;
import com.leanquiz.modules.economy.useritem.dtos.DetailUserItemResponse;
import com.leanquiz.modules.economy.useritem.dtos.UseItemRequest;
import com.leanquiz.modules.mock.user.User;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class UserItemServiceImpl implements UserItemService {

    private final UserItemRepository userItemRepository;
    private final UserItemMapper mapper;

    @Override
    public DetailUserItemResponse addOneItemToUser(UUID userId, CreateUserItemRequest createUserItemRequest) {
        createUserItemRequest.setUserId(userId);

        UserItem userItem = userItemRepository.findByUserIdAndItemId(
                createUserItemRequest.getUserId(), createUserItemRequest.getItemId());

        if (userItem != null) {
            userItem.setQuantity(userItem.getQuantity() + createUserItemRequest.getQuantity());
        } else {
            userItem = mapper.toEntity(createUserItemRequest);
        }

        userItem = userItemRepository.save(userItem);

        return mapper.toDetailResponseDto(userItem);
    }

    @Override
    public List<DetailUserItemResponse> addMultipleItemsToUser(
            UUID userId, OpenedChestResultResponse openedChestResultResponse) {

        List<CreateUserItemRequest> createUserItemRequests =
                openedChestResultResponse.getDroppedItems().entrySet().stream()
                        .map(entry -> CreateUserItemRequest.builder()
                                .userId(userId)
                                .itemId(entry.getKey())
                                .quantity(entry.getValue())
                                .build())
                        .toList();

        List<UserItem> itemsToSave = new ArrayList<>();
        List<UserItem> existingUserItems = userItemRepository.findByUserId(userId);
        HashMap<UUID, UserItem> userItemMap = new HashMap<>();

        existingUserItems.forEach(userItem -> userItemMap.put(userItem.getItem().getId(), userItem));

        createUserItemRequests.forEach(request -> {
            if (userItemMap.containsKey(request.getItemId())) {
                UserItem existingUserItem = userItemMap.get(request.getItemId());
                existingUserItem.setQuantity(existingUserItem.getQuantity() + request.getQuantity());
                itemsToSave.add(existingUserItem);
            } else {
                UserItem userItem = mapper.toEntity(request);
                userItem.setUser(User.builder().id(request.getUserId()).build());
                userItem.setItem(Item.builder().id(request.getItemId()).build());
                itemsToSave.add(userItem);
            }
        });

        List<UserItem> savedItems = userItemRepository.saveAll(itemsToSave);

        return savedItems.stream().map(mapper::toDetailResponseDto).toList();
    }

    @Override
    public DetailUserItemResponse updateUserItemQuantity(UUID userId, UseItemRequest useItemRequest) {
        UserItem userItem = userItemRepository.findByUserIdAndItemId(userId, useItemRequest.getItemId());
        if (userItem == null) {
            throw new AppException(ErrorCode.USER_ITEM_NOT_FOUND);
        }

        int quantity = userItem.getQuantity() - useItemRequest.getQuantity();
        if (quantity < 0) {
            throw new AppException(ErrorCode.USER_ITEM_QUANTITY_INVALID);
        } else if (quantity == 0) {
            userItem.setQuantity(0);
            userItemRepository.delete(userItem);
            return mapper.toDetailResponseDto(userItem);
        }
        userItem.setQuantity(quantity);
        userItemRepository.save(userItem);

        return mapper.toDetailResponseDto(userItem);
    }
}
