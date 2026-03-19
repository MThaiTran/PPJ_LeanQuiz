package com.leanquiz.modules.economy.useritem;

import java.util.UUID;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.leanquiz.common.base.controller.BaseGenericCrudController;
import com.leanquiz.modules.economy.useritem.dtos.CreateUserItemRequest;
import com.leanquiz.modules.economy.useritem.dtos.UpdateUserItemRequest;
import com.leanquiz.modules.economy.useritem.dtos.UserItemResponse;

@RestController
@RequestMapping(path = "/user-items")
public class UserItemController
        extends BaseGenericCrudController<
                UserItem, UUID, UserItemResponse, CreateUserItemRequest, UpdateUserItemRequest> {

    public UserItemController(UserItemService service) {
        super(service);
    }
}
