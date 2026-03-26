package com.leanquiz.modules.economy.chest;

import java.util.List;
import java.util.UUID;

import com.leanquiz.common.api.ApiResponse;
import com.leanquiz.common.exception.AppException;
import com.leanquiz.modules.economy.chest.dtos.DetailChestResponse;
import com.leanquiz.modules.economy.chest.dtos.SimpleChestResponse;
import com.leanquiz.modules.economy.chestitem.dtos.DetailChestItemResponse;
import org.springframework.stereotype.Service;

import com.leanquiz.common.base.service.BaseGenericCrudService;
import com.leanquiz.common.exception.ErrorCode;
import com.leanquiz.modules.economy.chest.dtos.CreateChestRequest;
import com.leanquiz.modules.economy.chest.dtos.UpdateChestRequest;

@Service
public class ChestService
        extends BaseGenericCrudService<Chest, UUID, SimpleChestResponse, CreateChestRequest, UpdateChestRequest> {
    private final ChestRepository chestRepository;

    public ChestService(ChestRepository chestRepository, ChestMapper mapper) {
        super(chestRepository, mapper);
        this.chestRepository = chestRepository;
    }

    @Override
    protected ErrorCode getEntityNotFoundErrorCode() {
        return ErrorCode.CHEST_NOT_FOUND;
    }

    public DetailChestResponse getAllChestItemsByChestId(UUID chestId) {
        Chest chest = chestRepository.getAllChestItemsByChestId(chestId).orElseThrow(()-> new AppException(ErrorCode.CHEST_NOT_FOUND));
        return ((ChestMapper) mapper).toDetailResponseDto(chest);
    }
}
