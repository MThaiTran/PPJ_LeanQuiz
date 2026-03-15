package com.leanquiz.modules.economy.ItemType;

import java.util.UUID;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.leanquiz.common.base.controller.BaseGenericCrudController;
import com.leanquiz.modules.economy.ItemType.dtos.CreateItemTypeRequest;
import com.leanquiz.modules.economy.ItemType.dtos.ItemTypeResponse;
import com.leanquiz.modules.economy.ItemType.dtos.UpdateItemTypeRequest;

@RestController
@RequestMapping(path = "/item-types")
public class ItemTypeController extends BaseGenericCrudController<ItemType, UUID, ItemTypeResponse, CreateItemTypeRequest, UpdateItemTypeRequest> {

    public ItemTypeController(ItemTypeService service) {
        super(service);
    }
}

