package com.leanquiz.modules.competitive.matchquestion;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.leanquiz.common.base.service.BaseGenericCrudService;
import com.leanquiz.common.exception.ErrorCode;
import com.leanquiz.modules.competitive.matchquestion.dtos.CreateMatchQuestionRequest;
import com.leanquiz.modules.competitive.matchquestion.dtos.MatchQuestionResponse;
import com.leanquiz.modules.competitive.matchquestion.dtos.UpdateMatchQuestionRequest;

@Service
public class MatchQuestionService extends BaseGenericCrudService<
        MatchQuestion, UUID, MatchQuestionResponse, CreateMatchQuestionRequest, UpdateMatchQuestionRequest> {

    public MatchQuestionService(MatchQuestionRepository repository, MatchQuestionMapper mapper) {
        super(repository, mapper);
    }

    @Override
    protected ErrorCode getEntityNotFoundErrorCode() {
        return ErrorCode.MATCH_QUESTION_NOT_FOUND;
    }
}

