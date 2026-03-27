package com.leanquiz.modules.economy.item;

import org.mapstruct.*;

import com.leanquiz.common.base.mapper.BaseGenericMapper;
import com.leanquiz.modules.economy.item.dtos.CreateItemRequest;
import com.leanquiz.modules.economy.item.dtos.DetailItemResponse;
import com.leanquiz.modules.economy.item.dtos.SimpleItemResponse;
import com.leanquiz.modules.economy.item.dtos.UpdateItemRequest;
import com.leanquiz.modules.economy.itemtype.ItemTypeMapper;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
        uses = ItemTypeMapper.class)
public interface ItemMapper extends BaseGenericMapper<Item, CreateItemRequest, UpdateItemRequest, SimpleItemResponse> {

    @Override
    @Mapping(target = "itemType.id", source = "itemTypeId")
    Item toEntity(CreateItemRequest createItemRequest);

    DetailItemResponse toDetailResponse(Item entity);

    @Override
    @Mapping(target = "itemType", ignore = true)
    void updateEntityFromDto(UpdateItemRequest updateItemRequest, @MappingTarget Item entity);
}
