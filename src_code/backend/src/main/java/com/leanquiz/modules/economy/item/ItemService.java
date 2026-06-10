package com.leanquiz.modules.economy.item;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.leanquiz.modules.economy.item.dtos.CreateItemRequest;
import com.leanquiz.modules.economy.item.dtos.ItemResponse;
import com.leanquiz.modules.economy.item.dtos.SummaryItemResponse;
import com.leanquiz.modules.economy.item.dtos.UpdateItemRequest;

public interface ItemService {

    Page<SummaryItemResponse> getAll(Pageable pageable);

    ItemResponse getOne(UUID id);

    SummaryItemResponse createOne(CreateItemRequest createItemRequest);

    SummaryItemResponse updateOne(UUID id, UpdateItemRequest updateRequestDto);

    void deleteOne(UUID id);

    List<SummaryItemResponse> getAllItemByItemTypeId(UUID itemTypeId);
}
