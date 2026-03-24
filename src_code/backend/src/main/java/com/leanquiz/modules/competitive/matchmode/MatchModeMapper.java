package com.leanquiz.modules.competitive.matchmode;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.leanquiz.common.base.mapper.BaseGenericMapper;
import com.leanquiz.modules.competitive.matchmode.dtos.CreateMatchModeRequest;
import com.leanquiz.modules.competitive.matchmode.dtos.MatchModeResponse;
import com.leanquiz.modules.competitive.matchmode.dtos.UpdateMatchModeRequest;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface MatchModeMapper extends BaseGenericMapper<
        MatchMode, CreateMatchModeRequest, UpdateMatchModeRequest, MatchModeResponse> {}

