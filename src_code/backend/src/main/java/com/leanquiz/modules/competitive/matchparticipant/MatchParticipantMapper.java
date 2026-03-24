package com.leanquiz.modules.competitive.matchparticipant;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.leanquiz.common.base.mapper.BaseGenericMapper;
import com.leanquiz.modules.competitive.matchparticipant.dtos.CreateMatchParticipantRequest;
import com.leanquiz.modules.competitive.matchparticipant.dtos.MatchParticipantResponse;
import com.leanquiz.modules.competitive.matchparticipant.dtos.UpdateMatchParticipantRequest;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface MatchParticipantMapper extends BaseGenericMapper<
        MatchParticipant, CreateMatchParticipantRequest, UpdateMatchParticipantRequest, MatchParticipantResponse> {}

