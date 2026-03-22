package com.leanquiz.modules.economy.chest;

import java.util.List;
import java.util.UUID;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import com.leanquiz.common.api.ApiResponse;
import com.leanquiz.common.base.controller.BaseGenericCrudController;
import com.leanquiz.modules.economy.chest.dtos.ChestResponse;
import com.leanquiz.modules.economy.chest.dtos.CreateChestRequest;
import com.leanquiz.modules.economy.chest.dtos.UpdateChestRequest;
import com.leanquiz.modules.economy.chestitem.ChestItemService;
import com.leanquiz.modules.economy.chestitem.dtos.ChestItemResponse;
import com.leanquiz.modules.economy.chestitem.dtos.CreateChestItemRequest;
import com.leanquiz.modules.economy.chestitem.dtos.UpdateChestItemRequest;

@RestController
@RequestMapping(path = "/chests")
public class ChestController
        extends BaseGenericCrudController<Chest, UUID, ChestResponse, CreateChestRequest, UpdateChestRequest> {

    private final ChestService chestService;
    private final ChestItemService chestItemService;

    public ChestController(ChestService chestService, ChestItemService chestItemService) {
        super(chestService);
        this.chestService = chestService;
        this.chestItemService = chestItemService;
    }

    @GetMapping("/{chestId}/items")
    public ApiResponse<List<ChestItemResponse>> getAllChestItems(@PathVariable("chestId") UUID chestId) {
        ApiResponse response = new ApiResponse<>();

        response.setData(chestItemService.getAllChestItemsByChestId(chestId));
        return response;
    }

    @GetMapping("/{chestId}/items/{chestItemId}")
    public ApiResponse<ChestItemResponse> getOneChestItem(
            @PathVariable("chestId") UUID chestId, @PathVariable("chestItemId") UUID chestItemId) {
        ApiResponse response = new ApiResponse<>();

        response.setData(chestItemService.getOne(chestItemId));
        return response;
    }

    @PostMapping("/{chestId}/items")
    public ApiResponse<ChestItemResponse> addOneItemToChest(
            @PathVariable("chestId") UUID chestId, @RequestBody @Valid CreateChestItemRequest createChestItemRequest) {
        ApiResponse response = new ApiResponse<>();

        response.setData(chestItemService.addOneItemToChest(chestId, createChestItemRequest));
        return response;
    }

    @PatchMapping("/{chestId}/items/{chestItemId}")
    public ApiResponse<ChestItemResponse> updateOneChestItem(
            @PathVariable("chestId") UUID chestId,
            @PathVariable("chestItemId") UUID chestItemId,
            @RequestBody @Valid UpdateChestItemRequest updateChestItemRequest) {
        ApiResponse response = new ApiResponse<>();

        response.setData(chestItemService.updateOneChestItem(chestId, chestItemId, updateChestItemRequest));
        return response;
    }

    @DeleteMapping("/{chestId}/items/{chestItemId}")
    public ApiResponse<Void> deleteOneItemFromChest(
            @PathVariable("chestId") UUID chestId, @PathVariable("chestItemId") UUID chestItemId) {
        ApiResponse response = new ApiResponse<>();

        chestItemService.deleteOneItemFromChest(chestId, chestItemId);
        return response;
    }
}
