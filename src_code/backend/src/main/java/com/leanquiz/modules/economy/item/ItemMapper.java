package com.leanquiz.modules.economy.item;

import com.leanquiz.modules.economy.itemtype.ItemType;
import com.leanquiz.modules.economy.itemtype.ItemTypeMapper;
import org.mapstruct.*;
import org.mapstruct.Builder;

import com.leanquiz.common.base.mapper.BaseGenericMapper;
import com.leanquiz.modules.economy.item.dtos.CreateItemRequest;
import com.leanquiz.modules.economy.item.dtos.ItemResponse;
import com.leanquiz.modules.economy.item.dtos.UpdateItemRequest;

import java.util.UUID;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
        uses = ItemTypeMapper.class,
        builder = @Builder(disableBuilder = true)
)
public interface ItemMapper extends BaseGenericMapper<Item, CreateItemRequest, UpdateItemRequest, ItemResponse> {

    @Override
    @Mapping(target = "itemType", source = "itemTypeId", qualifiedByName = "mapUuidToItemType")
    Item toEntity(CreateItemRequest createItemRequest);

    @Override
    ItemResponse toResponseDto(Item entity);

    @Override
    @Mapping(target = "itemType", source = "itemTypeId", qualifiedByName = "mapUuidToItemType")
    void updateEntityFromDto(UpdateItemRequest updateItemRequest, @MappingTarget Item entity);

    @Named("mapUuidToItemType")
    default ItemType mapUuidToItemType(UUID itemTypeId) {
        if (itemTypeId == null) {
            return null;
        }
        ItemType itemType = new ItemType();
        itemType.setId(itemTypeId);
        return itemType;
    }
}