package com.leanquiz.modules.economy.useritem;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.leanquiz.common.base.service.BaseGenericCrudService;
import com.leanquiz.common.exception.AppException;
import com.leanquiz.common.exception.ErrorCode;
import com.leanquiz.modules.economy.useritem.dtos.CreateUserItemRequest;
import com.leanquiz.modules.economy.useritem.dtos.UpdateUserItemRequest;
import com.leanquiz.modules.economy.useritem.dtos.UseItemRequest;
import com.leanquiz.modules.economy.useritem.dtos.UserItemResponse;

@Service
public class UserItemService
        extends BaseGenericCrudService<UserItem, UUID, UserItemResponse, CreateUserItemRequest, UpdateUserItemRequest> {

    private final UserItemRepository userItemRepository;

    public UserItemService(UserItemRepository userItemRepository, UserItemMapper mapper) {
        super(userItemRepository, mapper);
        this.userItemRepository = userItemRepository;
    }

    @Override
    protected ErrorCode getEntityNotFoundErrorCode() {
        return ErrorCode.USER_ITEM_NOT_FOUND;
    }

    public UserItemResponse addOneItemToUser(UUID userId, CreateUserItemRequest createUserItemRequest) {
        createUserItemRequest.setUserId(userId);
        UserItem userItem = mapper.toEntity(createUserItemRequest);
        userItemRepository.save(userItem);

        return mapper.toResponseDto(userItem);
    }

    public List<UserItemResponse> addMultipleItemsToUser(
            UUID userId, List<CreateUserItemRequest> createUserItemRequests) {
        //        createUserItemRequests.forEach(request -> request.setUserId(userId)); // Already set userId in the
        // mapper - EconomyManagerService File
        createUserItemRequests.forEach(request -> {
            UserItem userItem = userItemRepository.findByUserIdAndItemId(request.getUserId(), request.getItemId());
            if (userItem != null) {
                userItem.setQuantity(userItem.getQuantity() + request.getQuantity());
                userItemRepository.save(userItem);
            } else {
                UserItem newUserItem = mapper.toEntity(request);
                userItemRepository.save(newUserItem);
            }
        });

        List<UserItem> userItems =
                createUserItemRequests.stream().map(mapper::toEntity).toList();
        //        userItemRepository.saveAll(userItems);

        return userItems.stream().map(mapper::toResponseDto).toList();
    }

    public List<UserItemResponse> getAllByUserId(UUID userId) {
        List<UserItem> userItems = userItemRepository.findByUserId(userId);
        return userItems.stream().map(mapper::toResponseDto).toList();
    }

    public UserItemResponse updateUserItemQuantity(UUID userId, UseItemRequest useItemRequest) {
        UserItem userItem = userItemRepository.findByUserIdAndItemId(userId, useItemRequest.getItemId());
        if (userItem == null) {
            throw new AppException(ErrorCode.USER_NOT_FOUND);
        }

        int quantity = userItem.getQuantity() - useItemRequest.getQuantity();
        if (quantity < 0) {
            throw new AppException(ErrorCode.USER_ITEM_QUANTITY_INVALID);
        } else if (quantity == 0) {
            userItemRepository.delete(userItem);
            return null; // return a response indicating the item has been removed
        }
        userItem.setQuantity(quantity);
        userItemRepository.save(userItem);

        return mapper.toResponseDto(userItem);
    }
}
