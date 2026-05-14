package com.leanquiz.modules.economy.chest.impl;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.leanquiz.common.base.service.impl.BaseGenericCrudServiceImpl;
import com.leanquiz.common.exception.AppException;
import com.leanquiz.common.exception.ErrorCode;
import com.leanquiz.modules.economy.chest.Chest;
import com.leanquiz.modules.economy.chest.ChestMapper;
import com.leanquiz.modules.economy.chest.ChestRepository;
import com.leanquiz.modules.economy.chest.ChestService;
import com.leanquiz.modules.economy.chest.dtos.CreateChestRequest;
import com.leanquiz.modules.economy.chest.dtos.DetailChestResponse;
import com.leanquiz.modules.economy.chest.dtos.SimpleChestResponse;
import com.leanquiz.modules.economy.chest.dtos.UpdateChestRequest;

@Service
public class ChestServiceImpl
        extends BaseGenericCrudServiceImpl<Chest, UUID, SimpleChestResponse, CreateChestRequest, UpdateChestRequest>
        implements ChestService {
    private final ChestRepository chestRepository;

    public ChestServiceImpl(ChestRepository chestRepository, ChestMapper mapper) {
        super(chestRepository, mapper);
        this.chestRepository = chestRepository;
    }

    @Override
    protected ErrorCode getEntityNotFoundErrorCode() {
        return ErrorCode.CHEST_NOT_FOUND;
    }

    public DetailChestResponse getAllChestItemsByChestId(UUID chestId) {
        Chest chest = chestRepository
                .getAllChestItemsByChestId(chestId)
                .orElseThrow(() -> new AppException(ErrorCode.CHEST_NOT_FOUND));
        return ((ChestMapper) mapper).toDetailResponseDto(chest);
    }
}
