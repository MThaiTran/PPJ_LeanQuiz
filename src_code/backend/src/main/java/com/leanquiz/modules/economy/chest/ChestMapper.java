package com.leanquiz.modules.economy.chest;

import org.mapstruct.*;

import com.leanquiz.modules.economy.chest.dtos.ChestResponse;
import com.leanquiz.modules.economy.chest.dtos.CreateChestRequest;
import com.leanquiz.modules.economy.chest.dtos.SummaryChestResponse;
import com.leanquiz.modules.economy.chest.dtos.UpdateChestRequest;
import com.leanquiz.modules.economy.chestitem.ChestItemMapper;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
        uses = {ChestItemMapper.class})
public interface ChestMapper {

    // Ignore chestItemList to handle it manually in the service layer
    @Mapping(target = "chestItems", ignore = true)
    Chest toEntity(CreateChestRequest createChestRequest);

    @Mapping(target = "chestItems", ignore = true)
    void updateEntityFromDto(UpdateChestRequest request, @MappingTarget Chest entity);

    SummaryChestResponse toSummaryResponse(Chest chest);

    ChestResponse toResponseDto(Chest chest);
}
