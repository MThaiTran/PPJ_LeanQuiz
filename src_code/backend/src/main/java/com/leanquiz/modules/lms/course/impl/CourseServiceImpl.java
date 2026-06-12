package com.leanquiz.modules.lms.course.impl;

import com.leanquiz.common.exception.AppException;
import com.leanquiz.common.exception.ErrorCode;
import com.leanquiz.modules.lms.course.Course;
import com.leanquiz.modules.lms.course.CourseMapper;
import com.leanquiz.modules.lms.course.CourseRepository;
import com.leanquiz.modules.lms.course.CourseService;
import com.leanquiz.modules.lms.course.dtos.CreateCourseRequest;
import com.leanquiz.modules.lms.course.dtos.UpdateCourseRequest;
import com.leanquiz.modules.lms.course.dtos.CourseResponse;
import com.leanquiz.modules.lms.course.dtos.CourseSummaryResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

    private final CourseRepository repository;
    private final CourseMapper mapper;

    @Override
    @Transactional
    public CourseSummaryResponse createCourse(CreateCourseRequest request) {
        Course entity = mapper.toEntity(request);
        Course saved = repository.save(entity);
        return mapper.toSummaryResponseDto(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CourseSummaryResponse> getAll(Pageable pageable) {
        return repository.findAll(pageable).map(mapper::toSummaryResponseDto);
    }

    @Override
    @Transactional(readOnly = true)
    public CourseResponse getOne(UUID id) {
        Course entity = repository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.LMS_COURSE_NOT_FOUND));
        return mapper.toResponseDto(entity);
    }

    @Override
    @Transactional
    public CourseSummaryResponse updateCourse(UUID id, UpdateCourseRequest request) {
        Course entity = repository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.LMS_COURSE_NOT_FOUND));

        mapper.updateEntityFromDto(request, entity);
        Course updated = repository.save(entity);

        return mapper.toSummaryResponseDto(updated);
    }

    @Override
    @Transactional
    public void deleteCourse(UUID id) {
        if (!repository.existsById(id)) {
            throw new AppException(ErrorCode.LMS_COURSE_NOT_FOUND);
        }
        repository.deleteById(id);
    }
}
