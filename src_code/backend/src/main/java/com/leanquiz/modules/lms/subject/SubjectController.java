package com.leanquiz.modules.lms.subject;

import com.leanquiz.common.api.ApiResponse;
import com.leanquiz.modules.lms.subject.dtos.CreateSubjectRequest;
import com.leanquiz.modules.lms.subject.dtos.UpdateSubjectRequest;
import com.leanquiz.modules.lms.subject.dtos.SubjectResponse;
import com.leanquiz.modules.lms.subject.dtos.SubjectSummaryResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping(path = "/subjects")
@RequiredArgsConstructor
public class SubjectController {

    private final SubjectService service;

    @GetMapping()
    public ResponseEntity<ApiResponse<?>> getAll(@ParameterObject Pageable pageable) {
        ApiResponse<Page<SubjectSummaryResponse>> response = new ApiResponse<>();
        response.setData(service.getAll(pageable));

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> getOne(@PathVariable("id") UUID id) {
        ApiResponse<SubjectResponse> response = new ApiResponse<>();
        response.setData(service.getOne(id));

        return ResponseEntity.ok(response);
    }

    @PostMapping()
    public ResponseEntity<ApiResponse<?>> createOne(@RequestBody @Valid CreateSubjectRequest request) {
        ApiResponse<SubjectSummaryResponse> response = new ApiResponse<>();
        response.setData(service.createSubject(request));

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> updateOne(
            @PathVariable("id") UUID id, @RequestBody @Valid UpdateSubjectRequest request) {
        ApiResponse<SubjectSummaryResponse> response = new ApiResponse<>();
        response.setData(service.updateSubject(id, request));

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> deleteOne(@PathVariable("id") UUID id) {
        ApiResponse<Void> response = new ApiResponse<>();
        service.deleteSubject(id);

        return ResponseEntity.ok(response);
    }
}
