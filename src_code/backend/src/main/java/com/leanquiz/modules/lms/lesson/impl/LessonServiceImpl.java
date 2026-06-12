package com.leanquiz.modules.lms.lesson.impl;

import com.leanquiz.common.exception.AppException;
import com.leanquiz.common.exception.ErrorCode;
import com.leanquiz.modules.lms.lesson.Lesson;
import com.leanquiz.modules.lms.lesson.LessonMapper;
import com.leanquiz.modules.lms.lesson.LessonRepository;
import com.leanquiz.modules.lms.lesson.LessonService;
import com.leanquiz.modules.lms.lesson.dtos.CreateLessonRequest;
import com.leanquiz.modules.lms.lesson.dtos.UpdateLessonRequest;
import com.leanquiz.modules.lms.lesson.dtos.LessonResponse;
import com.leanquiz.modules.lms.lesson.dtos.LessonSummaryResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class LessonServiceImpl implements LessonService {

    private final LessonRepository repository;
    private final LessonMapper mapper;

    @Override
    @Transactional
    public LessonSummaryResponse createLesson(CreateLessonRequest request) {
        Lesson entity = mapper.toEntity(request);
        Lesson saved = repository.save(entity);
        return mapper.toSummaryResponseDto(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<LessonSummaryResponse> getAll(Pageable pageable) {
        return repository.findAll(pageable).map(mapper::toSummaryResponseDto);
    }

    @Override
    @Transactional(readOnly = true)
    public LessonResponse getOne(UUID id) {
        Lesson entity = repository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.LMS_LESSON_NOT_FOUND));
        return mapper.toResponseDto(entity);
    }

    @Override
    @Transactional
    public LessonSummaryResponse updateLesson(UUID id, UpdateLessonRequest request) {
        Lesson entity = repository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.LMS_LESSON_NOT_FOUND));

        mapper.updateEntityFromDto(request, entity);
        Lesson updated = repository.save(entity);

        return mapper.toSummaryResponseDto(updated);
    }

    @Override
    @Transactional
    public void deleteLesson(UUID id) {
        if (!repository.existsById(id)) {
            throw new AppException(ErrorCode.LMS_LESSON_NOT_FOUND);
        }
        repository.deleteById(id);
    }
}
