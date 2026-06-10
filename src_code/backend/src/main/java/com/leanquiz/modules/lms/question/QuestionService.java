package com.leanquiz.modules.lms.question;

import java.util.List;

import com.leanquiz.modules.lms.question.dtos.CreateQuestionRequest;
import com.leanquiz.modules.lms.question.dtos.QuestionResponse;
import com.leanquiz.modules.lms.question.dtos.UpdateQuestionRequest;

public interface QuestionService {

    List<QuestionResponse> createMultiQuestions(List<CreateQuestionRequest> requestList);

    //    Page<QuestionResponse> getAll(Pageable pageable);

    List<QuestionResponse> getAll();

    QuestionResponse getOne(String id);

    QuestionResponse createOne(CreateQuestionRequest request);

    QuestionResponse updateOne(String id, UpdateQuestionRequest request);

    void deleteOne(String id);
}
