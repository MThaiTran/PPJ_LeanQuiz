package com.leanquiz.modules.economy.ItemType;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import com.leanquiz.common.base.mapper.BaseGenericMapper;
import com.leanquiz.modules.economy.ItemType.dtos.CreateItemTypeRequest;
import com.leanquiz.modules.economy.ItemType.dtos.ItemTypeResponse;
import com.leanquiz.modules.economy.ItemType.dtos.UpdateItemTypeRequest;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ItemTypeMapper extends BaseGenericMapper<ItemType, CreateItemTypeRequest, UpdateItemTypeRequest, ItemTypeResponse> {}

