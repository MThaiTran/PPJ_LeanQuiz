package com.leanquiz.modules.lms.lesson;

import com.leanquiz.modules.lms.lesson.dtos.CreateLessonRequest;
import com.leanquiz.modules.lms.lesson.dtos.UpdateLessonRequest;
import com.leanquiz.modules.lms.lesson.dtos.LessonResponse;
import com.leanquiz.modules.lms.lesson.dtos.LessonSummaryResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface LessonService {

    LessonSummaryResponse createLesson(CreateLessonRequest request);

    Page<LessonSummaryResponse> getAll(Pageable pageable);

    LessonResponse getOne(UUID id);

    LessonSummaryResponse updateLesson(UUID id, UpdateLessonRequest request);

    void deleteLesson(UUID id);
}
