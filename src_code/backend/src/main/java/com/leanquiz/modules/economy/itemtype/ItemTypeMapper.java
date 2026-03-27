package com.leanquiz.modules.economy.itemtype;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.leanquiz.common.base.mapper.BaseGenericMapper;
import com.leanquiz.modules.economy.itemtype.dtos.CreateItemTypeRequest;
import com.leanquiz.modules.economy.itemtype.dtos.SimpleItemTypeResponse;
import com.leanquiz.modules.economy.itemtype.dtos.UpdateItemTypeRequest;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface ItemTypeMapper
        extends BaseGenericMapper<ItemType, CreateItemTypeRequest, UpdateItemTypeRequest, SimpleItemTypeResponse> {}
