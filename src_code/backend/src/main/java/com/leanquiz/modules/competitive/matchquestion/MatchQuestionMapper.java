package com.leanquiz.modules.competitive.matchquestion;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.leanquiz.common.base.mapper.BaseGenericMapper;
import com.leanquiz.modules.competitive.matchquestion.dtos.CreateMatchQuestionRequest;
import com.leanquiz.modules.competitive.matchquestion.dtos.MatchQuestionResponse;
import com.leanquiz.modules.competitive.matchquestion.dtos.UpdateMatchQuestionRequest;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface MatchQuestionMapper extends BaseGenericMapper<
        MatchQuestion, CreateMatchQuestionRequest, UpdateMatchQuestionRequest, MatchQuestionResponse> {}

