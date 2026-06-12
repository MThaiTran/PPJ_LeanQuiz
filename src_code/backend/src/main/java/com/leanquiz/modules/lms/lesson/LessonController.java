package com.leanquiz.modules.lms.lesson;

import com.leanquiz.common.api.ApiResponse;
import com.leanquiz.modules.lms.lesson.dtos.CreateLessonRequest;
import com.leanquiz.modules.lms.lesson.dtos.UpdateLessonRequest;
import com.leanquiz.modules.lms.lesson.dtos.LessonResponse;
import com.leanquiz.modules.lms.lesson.dtos.LessonSummaryResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping(path = "/lessons")
@RequiredArgsConstructor
public class LessonController {

    private final LessonService service;

    @GetMapping()
    public ResponseEntity<ApiResponse<?>> getAll(@ParameterObject Pageable pageable) {
        ApiResponse<Page<LessonSummaryResponse>> response = new ApiResponse<>();
        response.setData(service.getAll(pageable));

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> getOne(@PathVariable("id") UUID id) {
        ApiResponse<LessonResponse> response = new ApiResponse<>();
        response.setData(service.getOne(id));

        return ResponseEntity.ok(response);
    }

    @PostMapping()
    public ResponseEntity<ApiResponse<?>> createOne(@RequestBody @Valid CreateLessonRequest request) {
        ApiResponse<LessonSummaryResponse> response = new ApiResponse<>();
        response.setData(service.createLesson(request));

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> updateOne(
            @PathVariable("id") UUID id, @RequestBody @Valid UpdateLessonRequest request) {
        ApiResponse<LessonSummaryResponse> response = new ApiResponse<>();
        response.setData(service.updateLesson(id, request));

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> deleteOne(@PathVariable("id") UUID id) {
        ApiResponse<Void> response = new ApiResponse<>();
        service.deleteLesson(id);

        return ResponseEntity.ok(response);
    }
}
