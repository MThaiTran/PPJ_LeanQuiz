package com.leanquiz.modules.economy.Item;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import com.leanquiz.common.base.mapper.BaseGenericMapper;
import com.leanquiz.modules.economy.Item.dtos.CreateItemRequest;
import com.leanquiz.modules.economy.Item.dtos.ItemResponse;
import com.leanquiz.modules.economy.Item.dtos.UpdateItemRequest;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ItemMapper extends BaseGenericMapper<Item, CreateItemRequest, UpdateItemRequest, ItemResponse> {}
