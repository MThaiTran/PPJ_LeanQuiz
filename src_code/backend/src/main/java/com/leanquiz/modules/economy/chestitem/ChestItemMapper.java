package com.leanquiz.modules.economy.chestitem;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.leanquiz.common.base.mapper.BaseGenericMapper;
import com.leanquiz.modules.economy.chestitem.dtos.ChestItemResponse;
import com.leanquiz.modules.economy.chestitem.dtos.CreateChestItemRequest;
import com.leanquiz.modules.economy.chestitem.dtos.UpdateChestItemRequest;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface ChestItemMapper
        extends BaseGenericMapper<ChestItem, CreateChestItemRequest, UpdateChestItemRequest, ChestItemResponse> {}
