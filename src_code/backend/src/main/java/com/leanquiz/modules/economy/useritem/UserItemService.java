package com.leanquiz.modules.economy.useritem;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.leanquiz.common.base.service.BaseGenericCrudService;
import com.leanquiz.common.exception.ErrorCode;
import com.leanquiz.modules.economy.useritem.dtos.CreateUserItemRequest;
import com.leanquiz.modules.economy.useritem.dtos.UpdateUserItemRequest;
import com.leanquiz.modules.economy.useritem.dtos.UserItemResponse;

@Service
public class UserItemService
        extends BaseGenericCrudService<UserItem, UUID, UserItemResponse, CreateUserItemRequest, UpdateUserItemRequest> {

    public UserItemService(UserItemRepository repository, UserItemMapper mapper) {
        super(repository, mapper);
    }

    @Override
    protected ErrorCode getEntityNotFoundErrorCode() {
        return ErrorCode.USER_ITEM_NOT_FOUND;
    }
}
