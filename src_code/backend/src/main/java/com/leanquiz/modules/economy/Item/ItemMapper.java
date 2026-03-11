package com.leanquiz.modules.economy.Item;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;

import com.leanquiz.modules.economy.Item.dtos.CreateItemRequest;
import com.leanquiz.modules.economy.Item.dtos.ItemResponse;
import com.leanquiz.modules.economy.Item.dtos.UpdateItemRequest;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ItemMapper {

    Item toItem(CreateItemRequest createItemRequest);

    ItemResponse toItemResponse(Item item);

    void updateItemFromDto(UpdateItemRequest updateItemRequest, @MappingTarget Item item);
}
