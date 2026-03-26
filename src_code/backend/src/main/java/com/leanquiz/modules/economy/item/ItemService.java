package com.leanquiz.modules.economy.item;

import java.util.List;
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

    private final ItemRepository itemRepository;

    public ItemService(ItemRepository itemRepository, ItemMapper mapper) {
        super(itemRepository, mapper);

        this.itemRepository = itemRepository;
    }

    @Override
    protected ErrorCode getEntityNotFoundErrorCode() {
        return ErrorCode.ITEM_NOT_FOUND;
    }

    public List<ItemResponse> getAllItemByItemTypeId(UUID itemTypeId){
        return itemRepository.findByItemTypeId(itemTypeId)
                .stream().toList().stream().map(mapper::toResponseDto).toList();
    }
}
