package com.leanquiz.modules.lms.subject;

import com.leanquiz.modules.lms.subject.dtos.SubjectResponse;
import com.leanquiz.modules.lms.subject.dtos.SubjectSummaryResponse;
import com.leanquiz.modules.lms.subject.dtos.CreateSubjectRequest;
import com.leanquiz.modules.lms.subject.dtos.UpdateSubjectRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.MappingConstants;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface SubjectMapper {

    @Mapping(target = "courses", ignore = true)
    Subject toEntity(CreateSubjectRequest request);

    SubjectResponse toResponseDto(Subject entity);

    SubjectSummaryResponse toSummaryResponseDto(Subject entity);

    @Mapping(target = "courses", ignore = true)
    void updateEntityFromDto(UpdateSubjectRequest request, @MappingTarget Subject entity);
}
