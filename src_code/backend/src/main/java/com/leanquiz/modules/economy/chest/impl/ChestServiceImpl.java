package com.leanquiz.modules.economy.chest.impl;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.leanquiz.common.exception.AppException;
import com.leanquiz.common.exception.ErrorCode;
import com.leanquiz.modules.economy.chest.Chest;
import com.leanquiz.modules.economy.chest.ChestMapper;
import com.leanquiz.modules.economy.chest.ChestRepository;
import com.leanquiz.modules.economy.chest.ChestService;
import com.leanquiz.modules.economy.chest.dtos.ChestResponse;
import com.leanquiz.modules.economy.chest.dtos.CreateChestRequest;
import com.leanquiz.modules.economy.chest.dtos.SummaryChestResponse;
import com.leanquiz.modules.economy.chest.dtos.UpdateChestRequest;
import com.leanquiz.modules.economy.chestitem.ChestItemService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ChestServiceImpl implements ChestService {

    private final ChestRepository chestRepository;
    private final ChestMapper mapper;
    private final ChestItemService chestItemService;

    public Page<SummaryChestResponse> getAll(Pageable pageable) {
        Page<Chest> res = chestRepository.findAll(pageable);
        return res.map(mapper::toSummaryResponse);
    }

    public ChestResponse getOne(UUID id) {
        Chest chest = chestRepository.findByIdFetch(id).orElseThrow(() -> new AppException(ErrorCode.CHEST_NOT_FOUND));
        return mapper.toResponseDto(chest);
    }

    public ChestResponse createOne(CreateChestRequest request) {
        Chest chest = mapper.toEntity(request);

        if (request.getChestItemList() != null && !request.getChestItemList().isEmpty()) {
            chest = chestRepository.save(chest);
            chest.setChestItems(chestItemService.addMultipleChestItems(chest.getId(), request.getChestItemList()));
        } else {
            chest = chestRepository.save(chest);
        }
        return mapper.toResponseDto(chest);
    }

    public ChestResponse updateOne(UUID chestId, UpdateChestRequest request) {
        Chest existingChest =
                chestRepository.findById(chestId).orElseThrow(() -> new AppException(ErrorCode.CHEST_NOT_FOUND));

        mapper.updateEntityFromDto(request, existingChest);

        if (request.getChestItemList() != null && !request.getChestItemList().isEmpty()) {
            existingChest = chestRepository.save(existingChest);
            //            existingChest.setChestItems(
            //                chestItemService.addMultipleChestItems(existingChest, request.getChestItemList())
            //            );
            //            need to append to existing chest items instead of replacing them, otherwise it will cause
            // problem when we want to update chest item (we need to remove all chest items and add them again)
            chestItemService.addMultipleChestItems(existingChest.getId(), request.getChestItemList());
        } else {
            existingChest = chestRepository.save(existingChest);
        }
        return mapper.toResponseDto(existingChest);
    }

    // In - development : do this also remove orphans/ cascade ?
    public void deleteOne(UUID id) {
        chestRepository.deleteById(id);
    }
}
