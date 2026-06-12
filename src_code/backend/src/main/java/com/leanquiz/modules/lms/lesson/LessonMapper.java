package com.leanquiz.modules.lms.lesson;

import com.leanquiz.modules.lms.lesson.dtos.LessonResponse;
import com.leanquiz.modules.lms.lesson.dtos.LessonSummaryResponse;
import com.leanquiz.modules.lms.lesson.dtos.CreateLessonRequest;
import com.leanquiz.modules.lms.lesson.dtos.UpdateLessonRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.MappingConstants;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface LessonMapper {

    @Mapping(target = "chapter", ignore = true)
    Lesson toEntity(CreateLessonRequest request);

    LessonResponse toResponseDto(Lesson entity);

    LessonSummaryResponse toSummaryResponseDto(Lesson entity);

    @Mapping(target = "chapter", ignore = true)
    void updateEntityFromDto(UpdateLessonRequest request, @MappingTarget Lesson entity);
}
