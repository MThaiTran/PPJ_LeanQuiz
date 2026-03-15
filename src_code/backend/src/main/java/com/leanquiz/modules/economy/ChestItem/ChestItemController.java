package com.leanquiz.modules.economy.ChestItem;

import java.util.UUID;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.leanquiz.common.base.controller.BaseGenericCrudController;
import com.leanquiz.modules.economy.ChestItem.dtos.ChestItemResponse;
import com.leanquiz.modules.economy.ChestItem.dtos.CreateChestItemRequest;
import com.leanquiz.modules.economy.ChestItem.dtos.UpdateChestItemRequest;

@RestController
@RequestMapping(path = "/chest-items")
public class ChestItemController extends BaseGenericCrudController<ChestItem, UUID, ChestItemResponse, CreateChestItemRequest, UpdateChestItemRequest> {

    public ChestItemController(ChestItemService service) {
        super(service);
    }
}

