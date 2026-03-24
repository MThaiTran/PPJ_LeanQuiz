package com.leanquiz.modules.competitive.matchroom;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.leanquiz.common.base.service.BaseGenericCrudService;
import com.leanquiz.common.exception.ErrorCode;
import com.leanquiz.modules.competitive.matchroom.dtos.CreateMatchRoomRequest;
import com.leanquiz.modules.competitive.matchroom.dtos.MatchRoomResponse;
import com.leanquiz.modules.competitive.matchroom.dtos.UpdateMatchRoomRequest;

@Service
public class MatchRoomService extends BaseGenericCrudService<
        MatchRoom, UUID, MatchRoomResponse, CreateMatchRoomRequest, UpdateMatchRoomRequest> {

    public MatchRoomService(MatchRoomRepository repository, MatchRoomMapper mapper) {
        super(repository, mapper);
    }

    @Override
    protected ErrorCode getEntityNotFoundErrorCode() {
        return ErrorCode.MATCH_ROOM_NOT_FOUND;
    }
}

