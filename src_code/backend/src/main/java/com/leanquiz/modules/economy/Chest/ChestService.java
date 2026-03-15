package com.leanquiz.modules.economy.Chest;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.leanquiz.common.base.service.BaseGenericCrudService;
import com.leanquiz.common.exception.ErrorCode;
import com.leanquiz.modules.economy.Chest.dtos.CreateChestRequest;
import com.leanquiz.modules.economy.Chest.dtos.ChestResponse;
import com.leanquiz.modules.economy.Chest.dtos.UpdateChestRequest;

@Service
public class ChestService extends BaseGenericCrudService<Chest, UUID, ChestResponse, CreateChestRequest, UpdateChestRequest> {

    public ChestService(ChestRepository repository, ChestMapper mapper) {
        super(repository, mapper);
    }

    @Override
    protected ErrorCode getEntityNotFoundErrorCode() {
        return ErrorCode.CHEST_NOT_FOUND;
    }
}

