package com.leanquiz.modules.competitive.matchmode;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.leanquiz.common.base.service.BaseGenericCrudService;
import com.leanquiz.common.exception.ErrorCode;
import com.leanquiz.modules.competitive.matchmode.dtos.CreateMatchModeRequest;
import com.leanquiz.modules.competitive.matchmode.dtos.MatchModeResponse;
import com.leanquiz.modules.competitive.matchmode.dtos.UpdateMatchModeRequest;

@Service
public class MatchModeService
        extends BaseGenericCrudService<MatchMode, UUID, MatchModeResponse, CreateMatchModeRequest, UpdateMatchModeRequest> {

    public MatchModeService(MatchModeRepository repository, MatchModeMapper mapper) {
        super(repository, mapper);
    }

    @Override
    protected ErrorCode getEntityNotFoundErrorCode() {
        return ErrorCode.MATCH_MODE_NOT_FOUND;
    }
}

