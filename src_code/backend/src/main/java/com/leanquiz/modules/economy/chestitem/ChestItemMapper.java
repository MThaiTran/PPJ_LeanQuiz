package com.leanquiz.modules.economy.chestitem;

import com.leanquiz.modules.economy.chest.ChestMapper;
import com.leanquiz.modules.economy.item.ItemMapper;
import org.mapstruct.*;

import com.leanquiz.common.base.mapper.BaseGenericMapper;
import com.leanquiz.modules.economy.chestitem.dtos.DetailChestItemResponse;
import com.leanquiz.modules.economy.chestitem.dtos.CreateChestItemRequest;
import com.leanquiz.modules.economy.chestitem.dtos.UpdateChestItemRequest;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
        uses = {ChestMapper.class, ItemMapper.class}
)
public interface ChestItemMapper{

    @Mapping(target = "item", ignore = true)
    ChestItem toEntity(CreateChestItemRequest request);

    DetailChestItemResponse toDetailResponseDto(ChestItem entity);

    @Mapping(target = "item", ignore = true)
    void updateEntityFromDto(UpdateChestItemRequest request, @MappingTarget ChestItem entity);
}
