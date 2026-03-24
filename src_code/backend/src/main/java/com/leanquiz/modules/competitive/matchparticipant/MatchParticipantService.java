package com.leanquiz.modules.competitive.matchparticipant;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.leanquiz.common.base.service.BaseGenericCrudService;
import com.leanquiz.common.exception.ErrorCode;
import com.leanquiz.modules.competitive.matchparticipant.dtos.CreateMatchParticipantRequest;
import com.leanquiz.modules.competitive.matchparticipant.dtos.MatchParticipantResponse;
import com.leanquiz.modules.competitive.matchparticipant.dtos.UpdateMatchParticipantRequest;

@Service
public class MatchParticipantService
        extends BaseGenericCrudService<MatchParticipant, UUID, MatchParticipantResponse, CreateMatchParticipantRequest, UpdateMatchParticipantRequest> {

    public MatchParticipantService(MatchParticipantRepository repository, MatchParticipantMapper mapper) {
        super(repository, mapper);
    }

    @Override
    protected ErrorCode getEntityNotFoundErrorCode() {
        return ErrorCode.MATCH_PARTICIPANT_NOT_FOUND;
    }
}

