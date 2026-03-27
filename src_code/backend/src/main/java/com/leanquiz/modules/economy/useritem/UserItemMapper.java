package com.leanquiz.modules.economy.useritem;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.leanquiz.modules.economy.useritem.dtos.CreateUserItemRequest;
import com.leanquiz.modules.economy.useritem.dtos.DetailUserItemResponse;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
        uses = {UserItemRepository.class})
public interface UserItemMapper {

    @Mapping(target = "user", ignore = true)
    @Mapping(target = "item", ignore = true)
    UserItem toEntity(CreateUserItemRequest createUserItemRequest);

    DetailUserItemResponse toDetailResponseDto(UserItem userItem);
}
