package com.leanquiz.modules.lms.course;

import com.leanquiz.common.api.ApiResponse;
import com.leanquiz.modules.lms.course.dtos.CreateCourseRequest;
import com.leanquiz.modules.lms.course.dtos.UpdateCourseRequest;
import com.leanquiz.modules.lms.course.dtos.CourseResponse;
import com.leanquiz.modules.lms.course.dtos.CourseSummaryResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping(path = "/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService service;

    @GetMapping()
    public ResponseEntity<ApiResponse<?>> getAll(@ParameterObject Pageable pageable) {
        ApiResponse<Page<CourseSummaryResponse>> response = new ApiResponse<>();
        response.setData(service.getAll(pageable));

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> getOne(@PathVariable("id") UUID id) {
        ApiResponse<CourseResponse> response = new ApiResponse<>();
        response.setData(service.getOne(id));

        return ResponseEntity.ok(response);
    }

    @PostMapping()
    public ResponseEntity<ApiResponse<?>> createOne(@RequestBody @Valid CreateCourseRequest request) {
        ApiResponse<CourseSummaryResponse> response = new ApiResponse<>();
        response.setData(service.createCourse(request));

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> updateOne(
            @PathVariable("id") UUID id, @RequestBody @Valid UpdateCourseRequest request) {
        ApiResponse<CourseSummaryResponse> response = new ApiResponse<>();
        response.setData(service.updateCourse(id, request));

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> deleteOne(@PathVariable("id") UUID id) {
        ApiResponse<Void> response = new ApiResponse<>();
        service.deleteCourse(id);

        return ResponseEntity.ok(response);
    }
}
