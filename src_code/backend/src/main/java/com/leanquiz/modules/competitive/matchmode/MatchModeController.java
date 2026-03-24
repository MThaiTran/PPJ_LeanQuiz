package com.leanquiz.modules.competitive.matchmode;

import java.util.UUID;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.leanquiz.common.base.controller.BaseGenericCrudController;
import com.leanquiz.modules.competitive.matchmode.dtos.CreateMatchModeRequest;
import com.leanquiz.modules.competitive.matchmode.dtos.MatchModeResponse;
import com.leanquiz.modules.competitive.matchmode.dtos.UpdateMatchModeRequest;

@RestController
@RequestMapping(path = "/match-modes")
public class MatchModeController extends BaseGenericCrudController<
        MatchMode, UUID, MatchModeResponse, CreateMatchModeRequest, UpdateMatchModeRequest> {

    public MatchModeController(MatchModeService service) {
        super(service);
    }
}

