package com.leanquiz.modules.economy.item;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.leanquiz.common.base.service.BaseGenericCrudService;
import com.leanquiz.common.exception.AppException;
import com.leanquiz.common.exception.ErrorCode;
import com.leanquiz.modules.economy.item.dtos.CreateItemRequest;
import com.leanquiz.modules.economy.item.dtos.DetailItemResponse;
import com.leanquiz.modules.economy.item.dtos.SimpleItemResponse;
import com.leanquiz.modules.economy.item.dtos.UpdateItemRequest;
import com.leanquiz.modules.economy.itemtype.ItemType;
import com.leanquiz.modules.economy.itemtype.ItemTypeRepository;

@Service
public class ItemService
        extends BaseGenericCrudService<Item, UUID, SimpleItemResponse, CreateItemRequest, UpdateItemRequest> {

    private final ItemRepository itemRepository;
    private final ItemTypeRepository itemTypeRepository;

    public ItemService(ItemRepository itemRepository, ItemMapper mapper, ItemTypeRepository itemTypeRepository) {
        super(itemRepository, mapper);

        this.itemRepository = itemRepository;
        this.itemTypeRepository = itemTypeRepository;
    }

    @Override
    protected ErrorCode getEntityNotFoundErrorCode() {
        return ErrorCode.ITEM_NOT_FOUND;
    }

    public List<SimpleItemResponse> getAllItemByItemTypeId(UUID itemTypeId) {
        return itemRepository.findByItemTypeId(itemTypeId).stream().toList().stream()
                .map(mapper::toResponseDto)
                .toList();
    }

    public List<DetailItemResponse> getAllItemWithDetail() {
        return itemRepository.findAllWithDetail().stream().toList().stream()
                .map(((ItemMapper) mapper)::toDetailResponse)
                .toList();
    }

    public DetailItemResponse getItemWithDetailById(UUID id) {
        Item item =
                itemRepository.findByIdWithDetail(id).orElseThrow(() -> new AppException(getEntityNotFoundErrorCode()));

        return ((ItemMapper) mapper).toDetailResponse(item);
    }

    @Override
    public SimpleItemResponse updateOne(UUID id, UpdateItemRequest updateRequestDto) {
        Item item = itemRepository.findById(id).orElseThrow(() -> new AppException(ErrorCode.ITEM_NOT_FOUND));

        if (updateRequestDto.getItemTypeId() != null) {
            if (!itemTypeRepository.existsById(updateRequestDto.getItemTypeId())) {
                throw new AppException(ErrorCode.ITEM_TYPE_NOT_FOUND);
            }

            item.setItemType(
                    ItemType.builder().id(updateRequestDto.getItemTypeId()).build());
        }

        mapper.updateEntityFromDto(updateRequestDto, item);
        return mapper.toResponseDto(itemRepository.save(item));
    }
}
