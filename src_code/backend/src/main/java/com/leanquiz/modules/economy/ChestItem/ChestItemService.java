package com.leanquiz.modules.economy.ChestItem;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.leanquiz.common.base.service.BaseGenericCrudService;
import com.leanquiz.common.exception.ErrorCode;
import com.leanquiz.modules.economy.ChestItem.dtos.CreateChestItemRequest;
import com.leanquiz.modules.economy.ChestItem.dtos.ChestItemResponse;
import com.leanquiz.modules.economy.ChestItem.dtos.UpdateChestItemRequest;

@Service
public class ChestItemService extends BaseGenericCrudService<ChestItem, UUID, ChestItemResponse, CreateChestItemRequest, UpdateChestItemRequest> {

    public ChestItemService(ChestItemRepository repository, ChestItemMapper mapper) {
        super(repository, mapper);
    }

    @Override
    protected ErrorCode getEntityNotFoundErrorCode() {
        return ErrorCode.CHEST_ITEM_NOT_FOUND;
    }
}

