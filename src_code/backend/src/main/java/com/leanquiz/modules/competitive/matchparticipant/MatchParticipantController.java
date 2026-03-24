package com.leanquiz.modules.competitive.matchparticipant;

import java.util.UUID;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.leanquiz.common.base.controller.BaseGenericCrudController;
import com.leanquiz.modules.competitive.matchparticipant.dtos.CreateMatchParticipantRequest;
import com.leanquiz.modules.competitive.matchparticipant.dtos.MatchParticipantResponse;
import com.leanquiz.modules.competitive.matchparticipant.dtos.UpdateMatchParticipantRequest;

@RestController
@RequestMapping(path = "/match-participants")
public class MatchParticipantController extends BaseGenericCrudController<
        MatchParticipant, UUID, MatchParticipantResponse, CreateMatchParticipantRequest, UpdateMatchParticipantRequest> {

    public MatchParticipantController(MatchParticipantService service) {
        super(service);
    }
}

