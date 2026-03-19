package com.leanquiz.modules.economy.chest;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.leanquiz.common.base.service.BaseGenericCrudService;
import com.leanquiz.common.exception.ErrorCode;
import com.leanquiz.modules.economy.chest.dtos.ChestResponse;
import com.leanquiz.modules.economy.chest.dtos.CreateChestRequest;
import com.leanquiz.modules.economy.chest.dtos.UpdateChestRequest;
import com.leanquiz.modules.economy.chestitem.ChestItemMapper;
import com.leanquiz.modules.economy.chestitem.ChestItemRepository;

@Service
public class ChestService
        extends BaseGenericCrudService<Chest, UUID, ChestResponse, CreateChestRequest, UpdateChestRequest> {

    private final ChestRepository chestRepository;
    private final ChestItemMapper chestItemMapper;
    private final ChestItemRepository chestItemRepository;

    public ChestService(
            ChestRepository chestRepository,
            ChestMapper mapper,
            ChestItemMapper chestItemMapper,
            ChestItemRepository chestItemRepository) {
        super(chestRepository, mapper);

        this.chestRepository = chestRepository;
        this.chestItemMapper = chestItemMapper;
        this.chestItemRepository = chestItemRepository;
    }

    @Override
    protected ErrorCode getEntityNotFoundErrorCode() {
        return ErrorCode.CHEST_NOT_FOUND;
    }
}
