package com.leanquiz.modules.economy.ChestItem;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import com.leanquiz.common.base.mapper.BaseGenericMapper;
import com.leanquiz.modules.economy.ChestItem.dtos.CreateChestItemRequest;
import com.leanquiz.modules.economy.ChestItem.dtos.ChestItemResponse;
import com.leanquiz.modules.economy.ChestItem.dtos.UpdateChestItemRequest;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ChestItemMapper extends BaseGenericMapper<ChestItem, CreateChestItemRequest, UpdateChestItemRequest, ChestItemResponse> {}

