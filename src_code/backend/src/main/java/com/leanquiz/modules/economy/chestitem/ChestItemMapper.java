package com.leanquiz.modules.economy.chestitem;

import org.mapstruct.*;

import com.leanquiz.modules.economy.chest.ChestMapper;
import com.leanquiz.modules.economy.chestitem.dtos.ChestItemResponse;
import com.leanquiz.modules.economy.chestitem.dtos.HandleChestItemRequest;
import com.leanquiz.modules.economy.item.ItemMapper;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
        uses = {ChestMapper.class, ItemMapper.class})
public interface ChestItemMapper {

    // Some has been ignored to handle manually in the service layer
    @Mapping(target = "item", ignore = true)
    ChestItem toEntity(HandleChestItemRequest request);

    ChestItemResponse toResponseDto(ChestItem entity);

    @Mapping(target = "item", ignore = true)
    void updateEntityFromDto(HandleChestItemRequest request, @MappingTarget ChestItem entity);
}
