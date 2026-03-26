package com.leanquiz.modules.economy.item;

import java.util.UUID;

import com.leanquiz.common.exception.AppException;
import com.leanquiz.modules.economy.itemtype.ItemType;
import com.leanquiz.modules.economy.itemtype.ItemTypeRepository;
import org.springframework.stereotype.Service;

import com.leanquiz.common.base.service.BaseGenericCrudService;
import com.leanquiz.common.exception.ErrorCode;
import com.leanquiz.modules.economy.item.dtos.CreateItemRequest;
import com.leanquiz.modules.economy.item.dtos.ItemResponse;
import com.leanquiz.modules.economy.item.dtos.UpdateItemRequest;

@Service
public class ItemService
        extends BaseGenericCrudService<Item, UUID, ItemResponse, CreateItemRequest, UpdateItemRequest> {

    public ItemService(ItemRepository repository, ItemMapper mapper) {
        super(repository, mapper);
    }

    @Override
    protected ErrorCode getEntityNotFoundErrorCode() {
        return ErrorCode.ITEM_NOT_FOUND;
    }
}
