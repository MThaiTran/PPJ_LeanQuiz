package com.leanquiz.modules.economy.UserItem;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import com.leanquiz.common.base.mapper.BaseGenericMapper;
import com.leanquiz.modules.economy.UserItem.dtos.CreateUserItemRequest;
import com.leanquiz.modules.economy.UserItem.dtos.UserItemResponse;
import com.leanquiz.modules.economy.UserItem.dtos.UpdateUserItemRequest;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserItemMapper extends BaseGenericMapper<UserItem, CreateUserItemRequest, UpdateUserItemRequest, UserItemResponse> {}

