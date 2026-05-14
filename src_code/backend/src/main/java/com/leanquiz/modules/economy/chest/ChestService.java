package com.leanquiz.modules.economy.chest;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.leanquiz.modules.economy.chest.dtos.ChestResponse;
import com.leanquiz.modules.economy.chest.dtos.CreateChestRequest;
import com.leanquiz.modules.economy.chest.dtos.SummaryChestResponse;
import com.leanquiz.modules.economy.chest.dtos.UpdateChestRequest;

public interface ChestService {

    Page<SummaryChestResponse> getAll(Pageable pageable);

    ChestResponse getOne(UUID id);

    ChestResponse createOne(CreateChestRequest request);

    ChestResponse updateOne(UUID chestId, UpdateChestRequest request);

    void deleteOne(UUID id);
}
