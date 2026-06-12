package com.leanquiz.modules.lms.question.dtos;

import java.util.List;

import jakarta.validation.Valid;

import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UpdateQuestionRequest {

    private String content;

    private String questionType;

    @Min(value = 0, message = "LMS_QUESTION_LEVEL_MINIMUM")
    private Integer level;

    @Valid
    private List<AnswerRequest> answers;
}
