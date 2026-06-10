package com.leanquiz.modules.lms.question;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.leanquiz.common.base.mapper.BaseGenericMapper;
import com.leanquiz.modules.lms.question.dtos.CreateQuestionRequest;
import com.leanquiz.modules.lms.question.dtos.QuestionResponse;
import com.leanquiz.modules.lms.question.dtos.UpdateQuestionRequest;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface QuestionMapper
        extends BaseGenericMapper<Question, CreateQuestionRequest, UpdateQuestionRequest, QuestionResponse> {}
