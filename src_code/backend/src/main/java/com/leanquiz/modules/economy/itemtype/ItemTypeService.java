package com.leanquiz.modules.economy.itemtype;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.leanquiz.common.base.service.BaseGenericCrudService;
import com.leanquiz.common.exception.ErrorCode;
import com.leanquiz.modules.economy.itemtype.dtos.CreateItemTypeRequest;
import com.leanquiz.modules.economy.itemtype.dtos.SimpleItemTypeResponse;
import com.leanquiz.modules.economy.itemtype.dtos.UpdateItemTypeRequest;

@Service
public class ItemTypeService
        extends BaseGenericCrudService<
                ItemType, UUID, SimpleItemTypeResponse, CreateItemTypeRequest, UpdateItemTypeRequest> {

    public ItemTypeService(ItemTypeRepository repository, ItemTypeMapper mapper) {
        super(repository, mapper);
    }

    @Override
    protected ErrorCode getEntityNotFoundErrorCode() {
        return ErrorCode.ITEM_TYPE_NOT_FOUND;
    }
}
