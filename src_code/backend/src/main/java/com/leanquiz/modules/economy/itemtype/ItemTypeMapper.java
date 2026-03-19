package com.leanquiz.modules.economy.itemtype;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import com.leanquiz.common.base.mapper.BaseGenericMapper;
import com.leanquiz.modules.economy.itemtype.dtos.CreateItemTypeRequest;
import com.leanquiz.modules.economy.itemtype.dtos.ItemTypeResponse;
import com.leanquiz.modules.economy.itemtype.dtos.UpdateItemTypeRequest;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ItemTypeMapper
        extends BaseGenericMapper<ItemType, CreateItemTypeRequest, UpdateItemTypeRequest, ItemTypeResponse> {}
