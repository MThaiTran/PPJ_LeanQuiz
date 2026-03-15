package com.leanquiz.modules.economy.UserItem;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.leanquiz.common.base.service.BaseGenericCrudService;
import com.leanquiz.common.exception.ErrorCode;
import com.leanquiz.modules.economy.UserItem.dtos.CreateUserItemRequest;
import com.leanquiz.modules.economy.UserItem.dtos.UserItemResponse;
import com.leanquiz.modules.economy.UserItem.dtos.UpdateUserItemRequest;

@Service
public class UserItemService extends BaseGenericCrudService<UserItem, UUID, UserItemResponse, CreateUserItemRequest, UpdateUserItemRequest> {

    public UserItemService(UserItemRepository repository, UserItemMapper mapper) {
        super(repository, mapper);
    }

    @Override
    protected ErrorCode getEntityNotFoundErrorCode() {
        return ErrorCode.USER_ITEM_NOT_FOUND;
    }
}

