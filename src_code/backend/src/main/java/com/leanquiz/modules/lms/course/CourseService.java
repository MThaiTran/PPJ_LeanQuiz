package com.leanquiz.modules.lms.course;

import com.leanquiz.modules.lms.course.dtos.CreateCourseRequest;
import com.leanquiz.modules.lms.course.dtos.UpdateCourseRequest;
import com.leanquiz.modules.lms.course.dtos.CourseResponse;
import com.leanquiz.modules.lms.course.dtos.CourseSummaryResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface CourseService {

    CourseSummaryResponse createCourse(CreateCourseRequest request);

    Page<CourseSummaryResponse> getAll(Pageable pageable);

    CourseResponse getOne(UUID id);

    CourseSummaryResponse updateCourse(UUID id, UpdateCourseRequest request);

    void deleteCourse(UUID id);
}
