package com.leanquiz.modules.lms.question.dtos;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreateQuestionRequest {

    @NotBlank(message = "LMS_QUESTION_CONTENT_REQUIRED")
    private String content;

    @NotBlank(message = "LMS_QUESTION_TYPE_REQUIRED")
    @JsonProperty("questionType")
    private String questionType;

    @Min(value = 0, message = "LMS_QUESTION_LEVEL_MINIMUM")
    private int level;

    @Valid
    @NotEmpty(message = "LMS_QUESTION_ANSWERS_REQUIRED")
    private List<AnswerRequest> answers;
}
