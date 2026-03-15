package com.leanquiz.modules.economy.ItemType;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.leanquiz.common.base.service.BaseGenericCrudService;
import com.leanquiz.common.exception.ErrorCode;
import com.leanquiz.modules.economy.ItemType.dtos.CreateItemTypeRequest;
import com.leanquiz.modules.economy.ItemType.dtos.ItemTypeResponse;
import com.leanquiz.modules.economy.ItemType.dtos.UpdateItemTypeRequest;

@Service
public class ItemTypeService extends BaseGenericCrudService<ItemType, UUID, ItemTypeResponse, CreateItemTypeRequest, UpdateItemTypeRequest> {

    public ItemTypeService(ItemTypeRepository repository, ItemTypeMapper mapper) {
        super(repository, mapper);
    }

    @Override
    protected ErrorCode getEntityNotFoundErrorCode() {
        return ErrorCode.ITEM_TYPE_NOT_FOUND;
    }
}

