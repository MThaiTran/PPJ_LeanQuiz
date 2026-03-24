package com.leanquiz.modules.competitive.h2hstat;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.leanquiz.common.base.service.BaseGenericCrudService;
import com.leanquiz.common.exception.ErrorCode;
import com.leanquiz.modules.competitive.h2hstat.dtos.CreateH2HStatRequest;
import com.leanquiz.modules.competitive.h2hstat.dtos.H2HStatResponse;
import com.leanquiz.modules.competitive.h2hstat.dtos.UpdateH2HStatRequest;

@Service
public class H2HStatService extends BaseGenericCrudService<
        H2HStat, UUID, H2HStatResponse, CreateH2HStatRequest, UpdateH2HStatRequest> {

    public H2HStatService(H2HStatRepository repository, H2HStatMapper mapper) {
        super(repository, mapper);
    }

    @Override
    protected ErrorCode getEntityNotFoundErrorCode() {
        return ErrorCode.H2H_STAT_NOT_FOUND;
    }
}

