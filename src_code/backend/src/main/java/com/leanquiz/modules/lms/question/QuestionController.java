package com.leanquiz.modules.lms.question;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.leanquiz.common.api.ApiResponse;
import com.leanquiz.modules.lms.question.dtos.CreateQuestionRequest;
import com.leanquiz.modules.lms.question.dtos.QuestionResponse;
import com.leanquiz.modules.lms.question.dtos.UpdateQuestionRequest;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/questions")
@RequiredArgsConstructor
public class QuestionController {

    private final QuestionService questionService;

    @GetMapping()
    public ResponseEntity<ApiResponse<?>> getAll() {
        ApiResponse<List<QuestionResponse>> response = new ApiResponse<>();
        response.setData(questionService.getAll());

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> getOne(@PathVariable String id) {
        ApiResponse<QuestionResponse> response = new ApiResponse<>();
        response.setData(questionService.getOne(id));

        return ResponseEntity.ok(response);
    }

    @PostMapping()
    public ResponseEntity<ApiResponse<?>> createQuestion(@RequestBody @Valid CreateQuestionRequest request) {
        ApiResponse<QuestionResponse> response = new ApiResponse<>();
        response.setData(questionService.createOne(request));

        return ResponseEntity.ok(response);
    }

    @PostMapping("/multi")
    public ResponseEntity<ApiResponse<?>> createMultiQuestions(@RequestBody List<CreateQuestionRequest> requestList) {
        ApiResponse<List<QuestionResponse>> response = new ApiResponse<>();
        response.setData(questionService.createMultiQuestions(requestList));

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> updateQuestion(
            @PathVariable String id, @RequestBody @Valid UpdateQuestionRequest request) {
        ApiResponse<QuestionResponse> response = new ApiResponse<>();
        response.setData(questionService.updateOne(id, request));

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public void deleteQuestion(@PathVariable String id) {
        questionService.deleteOne(id);
    }
}
