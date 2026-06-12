package com.leanquiz.modules.lms.course;

import com.leanquiz.modules.lms.course.dtos.CourseResponse;
import com.leanquiz.modules.lms.course.dtos.CourseSummaryResponse;
import com.leanquiz.modules.lms.course.dtos.CreateCourseRequest;
import com.leanquiz.modules.lms.course.dtos.UpdateCourseRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.MappingConstants;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface CourseMapper {

    @Mapping(target = "subject", ignore = true)
    Course toEntity(CreateCourseRequest request);

    CourseResponse toResponseDto(Course entity);

    CourseSummaryResponse toSummaryResponseDto(Course entity);

    @Mapping(target = "subject", ignore = true)
    void updateEntityFromDto(UpdateCourseRequest request, @MappingTarget Course entity);
}
