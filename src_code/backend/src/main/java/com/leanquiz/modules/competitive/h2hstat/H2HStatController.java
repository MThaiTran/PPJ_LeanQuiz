package com.leanquiz.modules.competitive.h2hstat;

import java.util.UUID;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.leanquiz.common.base.controller.BaseGenericCrudController;
import com.leanquiz.modules.competitive.h2hstat.dtos.CreateH2HStatRequest;
import com.leanquiz.modules.competitive.h2hstat.dtos.H2HStatResponse;
import com.leanquiz.modules.competitive.h2hstat.dtos.UpdateH2HStatRequest;

@RestController
@RequestMapping(path = "/h2h-stats")
public class H2HStatController extends BaseGenericCrudController<
        H2HStat, UUID, H2HStatResponse, CreateH2HStatRequest, UpdateH2HStatRequest> {

    public H2HStatController(H2HStatService service) {
        super(service);
    }
}

