package com.leanquiz.modules.competitive.matchroom;

import com.leanquiz.common.base.controller.BaseGenericCrudController;
import com.leanquiz.modules.competitive.matchroom.dtos.CreateMatchRoomRequest;
import com.leanquiz.modules.competitive.matchroom.dtos.MatchRoomResponse;
import com.leanquiz.modules.competitive.matchroom.dtos.UpdateMatchRoomRequest;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/match-rooms")
public class MatchRoomController extends
        BaseGenericCrudController<MatchRoom, UUID, MatchRoomResponse, CreateMatchRoomRequest, UpdateMatchRoomRequest> {
    public MatchRoomController(MatchRoomService service) {
        super(service);
    }
}
