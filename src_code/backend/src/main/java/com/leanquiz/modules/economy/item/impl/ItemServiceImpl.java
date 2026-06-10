package com.leanquiz.modules.economy.item.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.leanquiz.common.exception.AppException;
import com.leanquiz.common.exception.ErrorCode;
import com.leanquiz.modules.economy.item.Item;
import com.leanquiz.modules.economy.item.ItemMapper;
import com.leanquiz.modules.economy.item.ItemRepository;
import com.leanquiz.modules.economy.item.ItemService;
import com.leanquiz.modules.economy.item.dtos.*;
import com.leanquiz.modules.economy.itemtype.ItemType;
import com.leanquiz.modules.economy.itemtype.ItemTypeRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ItemServiceImpl implements ItemService {

    private final ItemRepository itemRepository;
    private final ItemTypeRepository itemTypeRepository;
    private final ItemMapper mapper;

    public Page<SummaryItemResponse> getAll(Pageable pageable) {
        Page<Item> res = itemRepository.findAll(pageable);
        return res.map(mapper::toSummaryResponse);
    }

    public ItemResponse getOne(UUID id) {
        Item item = itemRepository.findByIdFetch(id).orElseThrow(() -> new AppException(ErrorCode.ITEM_NOT_FOUND));
        return mapper.toResponseDto(item);
    }

    public SummaryItemResponse createOne(CreateItemRequest createItemRequest) {
        Item item = mapper.toEntity(createItemRequest);

        item = itemRepository.save(item);
        return mapper.toSummaryResponse(item);
    }

    public SummaryItemResponse updateOne(UUID id, UpdateItemRequest updateRequestDto) {
        Item item = itemRepository.findById(id).orElseThrow(() -> new AppException(ErrorCode.ITEM_NOT_FOUND));

        if (updateRequestDto.getItemTypeId() != null) {
            if (!itemTypeRepository.existsById(updateRequestDto.getItemTypeId())) {
                throw new AppException(ErrorCode.ITEM_TYPE_NOT_FOUND);
            }

            item.setItemType(
                    ItemType.builder().id(updateRequestDto.getItemTypeId()).build());
        }

        mapper.updateEntityFromDto(updateRequestDto, item);
        return mapper.toSummaryResponse(itemRepository.save(item));
    }

    public void deleteOne(UUID id) {
        itemRepository.deleteById(id);
    }

    @Deprecated
    public List<SummaryItemResponse> getAllItemByItemTypeId(UUID itemTypeId) {
        return itemRepository.findByItemTypeId(itemTypeId).stream()
                .map(mapper::toSummaryResponse)
                .toList();
    }

    // Is - Developing
    public Page<SummaryItemResponse> search(ItemFilter filter, Pageable pageable) {
        Specification<Item> spec = Specification.where((Specification<Item>) null);

        if (filter.getSearch() != null) {
            String searchPattern = "%" + filter.getSearch().toLowerCase() + "%";

            spec = spec.and((root, query, cb) -> {
                // 1. Check if the Item's own name matches
                var matchItemName = cb.like(cb.lower(root.get("name")), searchPattern);

                // 2. Check if the associated ItemType's name matches (Navigates the relationship)
                var matchItemTypeName = cb.like(cb.lower(root.join("itemType").get("name")), searchPattern);

                // 3. Combine them with an OR condition
                return cb.or(matchItemName, matchItemTypeName);
            });
        }

        if (filter.getMaxPrice() != null) {
            spec = spec.and((root, query, cb) -> cb.lessThanOrEqualTo(root.get("price"), filter.getMaxPrice()));
        }

        // This native method handles BOTH your dynamic filters and pagination perfectly
        return itemRepository.findAll(spec, pageable).map(mapper::toSummaryResponse);
    }
}
