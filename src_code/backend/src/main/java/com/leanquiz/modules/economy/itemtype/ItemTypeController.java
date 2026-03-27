package com.leanquiz.modules.economy.itemtype;

import java.util.UUID;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.leanquiz.common.base.controller.BaseGenericCrudController;
import com.leanquiz.modules.economy.itemtype.dtos.CreateItemTypeRequest;
import com.leanquiz.modules.economy.itemtype.dtos.SimpleItemTypeResponse;
import com.leanquiz.modules.economy.itemtype.dtos.UpdateItemTypeRequest;

@RestController
@RequestMapping(path = "/item-types")
public class ItemTypeController
        extends BaseGenericCrudController<
                ItemType, UUID, SimpleItemTypeResponse, CreateItemTypeRequest, UpdateItemTypeRequest> {

    public ItemTypeController(ItemTypeService service) {
        super(service);
    }
}
