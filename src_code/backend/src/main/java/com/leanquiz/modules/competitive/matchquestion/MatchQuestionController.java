package com.leanquiz.modules.competitive.matchquestion;

import java.util.UUID;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.leanquiz.common.base.controller.BaseGenericCrudController;
import com.leanquiz.modules.competitive.matchquestion.dtos.CreateMatchQuestionRequest;
import com.leanquiz.modules.competitive.matchquestion.dtos.MatchQuestionResponse;
import com.leanquiz.modules.competitive.matchquestion.dtos.UpdateMatchQuestionRequest;

@RestController
@RequestMapping(path = "/match-questions")
public class MatchQuestionController extends BaseGenericCrudController<
        MatchQuestion, UUID, MatchQuestionResponse, CreateMatchQuestionRequest, UpdateMatchQuestionRequest> {

    public MatchQuestionController(MatchQuestionService service) {
        super(service);
    }
}

