package com.leanquiz.modules.economy.chest;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.leanquiz.common.base.mapper.BaseGenericMapper;
import com.leanquiz.modules.economy.chest.dtos.CreateChestRequest;
import com.leanquiz.modules.economy.chest.dtos.DetailChestResponse;
import com.leanquiz.modules.economy.chest.dtos.SimpleChestResponse;
import com.leanquiz.modules.economy.chest.dtos.UpdateChestRequest;
import com.leanquiz.modules.economy.chestitem.ChestItemMapper;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
        uses = {ChestItemMapper.class})
public interface ChestMapper
        extends BaseGenericMapper<Chest, CreateChestRequest, UpdateChestRequest, SimpleChestResponse> {

    DetailChestResponse toDetailResponseDto(Chest chest);
}
