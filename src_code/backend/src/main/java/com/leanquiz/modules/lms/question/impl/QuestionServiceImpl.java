package com.leanquiz.modules.lms.question.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.leanquiz.common.exception.AppException;
import com.leanquiz.common.exception.ErrorCode;
import com.leanquiz.modules.lms.question.Question;
import com.leanquiz.modules.lms.question.QuestionMapper;
import com.leanquiz.modules.lms.question.QuestionRepository;
import com.leanquiz.modules.lms.question.QuestionService;
import com.leanquiz.modules.lms.question.dtos.CreateQuestionRequest;
import com.leanquiz.modules.lms.question.dtos.QuestionResponse;
import com.leanquiz.modules.lms.question.dtos.UpdateQuestionRequest;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class QuestionServiceImpl implements QuestionService {

    private final QuestionRepository questionRepository;
    private final QuestionMapper questionMapper;

    @Override
    public List<QuestionResponse> createMultiQuestions(List<CreateQuestionRequest> requestList) {
        List<Question> questions =
                requestList.stream().map(questionMapper::toEntity).toList();

        questions = questionRepository.saveAll(questions);
        return questions.stream().map(questionMapper::toResponseDto).toList();
    }

    @Override
    public List<QuestionResponse> getAll() {
        return questionRepository.findAll().stream()
                .map(questionMapper::toResponseDto)
                .toList();
    }

    @Override
    public QuestionResponse getOne(String id) {
        return questionRepository
                .findById(id)
                .map(questionMapper::toResponseDto)
                .orElseThrow(() -> new AppException(ErrorCode.LMS_QUESTION_NOT_FOUND));
    }

    @Override
    public QuestionResponse createOne(CreateQuestionRequest request) {
        Question question = questionMapper.toEntity(request);

        question = questionRepository.save(question);
        return questionMapper.toResponseDto(question);
    }

    @Override
    public QuestionResponse updateOne(String id, UpdateQuestionRequest request) {
        if (!questionRepository.existsById(id)) {
            throw new AppException(ErrorCode.LMS_QUESTION_NOT_FOUND);
        }

        Question question =
                questionRepository.findById(id).orElseThrow(() -> new AppException(ErrorCode.LMS_QUESTION_NOT_FOUND));

        questionMapper.updateEntityFromDto(request, question);
        question = questionRepository.save(question);
        return questionMapper.toResponseDto(question);
    }

    @Override
    public void deleteOne(String id) {
        if (!questionRepository.existsById(id)) {
            throw new AppException(ErrorCode.LMS_QUESTION_NOT_FOUND);
        }
        questionRepository.deleteById(id);
    }
}
