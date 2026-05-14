package com.leanquiz.modules.economy.itemtype;

import java.util.UUID;

import com.leanquiz.common.base.service.BaseGenericCrudService;
import com.leanquiz.modules.economy.itemtype.dtos.CreateItemTypeRequest;
import com.leanquiz.modules.economy.itemtype.dtos.ItemTypeResponse;
import com.leanquiz.modules.economy.itemtype.dtos.UpdateItemTypeRequest;

public interface ItemTypeService
        extends BaseGenericCrudService<
                ItemType, UUID, ItemTypeResponse, CreateItemTypeRequest, UpdateItemTypeRequest> {}
