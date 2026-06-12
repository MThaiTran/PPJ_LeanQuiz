package com.leanquiz.modules.lms.chapter;

import com.leanquiz.common.api.ApiResponse;
import com.leanquiz.modules.lms.chapter.dtos.CreateChapterRequest;
import com.leanquiz.modules.lms.chapter.dtos.UpdateChapterRequest;
import com.leanquiz.modules.lms.chapter.dtos.ChapterResponse;
import com.leanquiz.modules.lms.chapter.dtos.ChapterSummaryResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping(path = "/chapters")
@RequiredArgsConstructor
public class ChapterController {

    private final ChapterService service;

    @GetMapping()
    public ResponseEntity<ApiResponse<?>> getAll(@ParameterObject Pageable pageable) {
        ApiResponse<Page<ChapterSummaryResponse>> response = new ApiResponse<>();
        response.setData(service.getAll(pageable));

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> getOne(@PathVariable("id") UUID id) {
        ApiResponse<ChapterResponse> response = new ApiResponse<>();
        response.setData(service.getOne(id));

        return ResponseEntity.ok(response);
    }

    @PostMapping()
    public ResponseEntity<ApiResponse<?>> createOne(@RequestBody @Valid CreateChapterRequest request) {
        ApiResponse<ChapterSummaryResponse> response = new ApiResponse<>();
        response.setData(service.createChapter(request));

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> updateOne(
            @PathVariable("id") UUID id, @RequestBody @Valid UpdateChapterRequest request) {
        ApiResponse<ChapterSummaryResponse> response = new ApiResponse<>();
        response.setData(service.updateChapter(id, request));

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> deleteOne(@PathVariable("id") UUID id) {
        ApiResponse<Void> response = new ApiResponse<>();
        service.deleteChapter(id);

        return ResponseEntity.ok(response);
    }
}
