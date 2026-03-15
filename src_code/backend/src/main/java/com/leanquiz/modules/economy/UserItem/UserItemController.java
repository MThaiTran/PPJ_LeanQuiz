package com.leanquiz.modules.economy.UserItem;

import java.util.UUID;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.leanquiz.common.base.controller.BaseGenericCrudController;
import com.leanquiz.modules.economy.UserItem.dtos.CreateUserItemRequest;
import com.leanquiz.modules.economy.UserItem.dtos.UpdateUserItemRequest;
import com.leanquiz.modules.economy.UserItem.dtos.UserItemResponse;

@RestController
@RequestMapping(path = "/user-items")
public class UserItemController extends BaseGenericCrudController<UserItem, UUID, UserItemResponse, CreateUserItemRequest, UpdateUserItemRequest> {

    public UserItemController(UserItemService service) {
        super(service);
    }
}

