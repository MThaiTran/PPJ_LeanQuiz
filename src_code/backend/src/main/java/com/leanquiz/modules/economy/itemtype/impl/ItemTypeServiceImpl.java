package com.leanquiz.modules.economy.itemtype.impl;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.leanquiz.common.base.service.impl.BaseGenericCrudServiceImpl;
import com.leanquiz.common.exception.ErrorCode;
import com.leanquiz.modules.economy.itemtype.ItemType;
import com.leanquiz.modules.economy.itemtype.ItemTypeMapper;
import com.leanquiz.modules.economy.itemtype.ItemTypeRepository;
import com.leanquiz.modules.economy.itemtype.ItemTypeService;
import com.leanquiz.modules.economy.itemtype.dtos.CreateItemTypeRequest;
import com.leanquiz.modules.economy.itemtype.dtos.ItemTypeResponse;
import com.leanquiz.modules.economy.itemtype.dtos.UpdateItemTypeRequest;

@Service
public class ItemTypeServiceImpl
        extends BaseGenericCrudServiceImpl<
                ItemType, UUID, ItemTypeResponse, CreateItemTypeRequest, UpdateItemTypeRequest>
        implements ItemTypeService {

    public ItemTypeServiceImpl(ItemTypeRepository repository, ItemTypeMapper mapper) {
        super(repository, mapper);
    }

    @Override
    protected ErrorCode getEntityNotFoundErrorCode() {
        return ErrorCode.ITEM_TYPE_NOT_FOUND;
    }
}
