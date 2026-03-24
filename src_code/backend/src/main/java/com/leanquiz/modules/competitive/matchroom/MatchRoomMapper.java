package com.leanquiz.modules.competitive.matchroom;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.leanquiz.common.base.mapper.BaseGenericMapper;
import com.leanquiz.modules.competitive.matchroom.dtos.CreateMatchRoomRequest;
import com.leanquiz.modules.competitive.matchroom.dtos.MatchRoomResponse;
import com.leanquiz.modules.competitive.matchroom.dtos.UpdateMatchRoomRequest;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface MatchRoomMapper extends BaseGenericMapper<
        MatchRoom, CreateMatchRoomRequest, UpdateMatchRoomRequest, MatchRoomResponse> {}

