package com.leanquiz.modules.lms.question.dtos;

import java.util.List;

import jakarta.validation.Valid;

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

    @Valid
    private List<AnswerRequest> answers;
}
