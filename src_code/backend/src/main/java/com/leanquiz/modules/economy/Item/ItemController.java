package com.leanquiz.modules.economy.Item;

import java.util.UUID;

import org.springframework.web.bind.annotation.*;

import com.leanquiz.common.base.controller.BaseGenericCrudController;
import com.leanquiz.modules.economy.Item.dtos.CreateItemRequest;
import com.leanquiz.modules.economy.Item.dtos.ItemResponse;
import com.leanquiz.modules.economy.Item.dtos.UpdateItemRequest;

@RestController
@RequestMapping(path = "/items")
public class ItemController
        extends BaseGenericCrudController<Item, UUID, ItemResponse, CreateItemRequest, UpdateItemRequest> {

    public ItemController(ItemService service) {
        super(service);
    }
}
