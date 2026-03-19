package com.leanquiz.modules.economy.item;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import com.leanquiz.common.base.mapper.BaseGenericMapper;
import com.leanquiz.modules.economy.item.dtos.CreateItemRequest;
import com.leanquiz.modules.economy.item.dtos.ItemResponse;
import com.leanquiz.modules.economy.item.dtos.UpdateItemRequest;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ItemMapper extends BaseGenericMapper<Item, CreateItemRequest, UpdateItemRequest, ItemResponse> {}
