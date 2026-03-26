package com.leanquiz.modules.economy.chest;

import java.util.List;
import java.util.UUID;

import com.leanquiz.modules.economy.chest.dtos.DetailChestResponse;
import com.leanquiz.modules.economy.chestitem.dtos.CreateChestItemRequest;
import com.leanquiz.modules.economy.chestitem.dtos.UpdateChestItemRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import com.leanquiz.common.api.ApiResponse;
import com.leanquiz.common.base.controller.BaseGenericCrudController;
import com.leanquiz.modules.economy.chest.dtos.SimpleChestResponse;
import com.leanquiz.modules.economy.chest.dtos.CreateChestRequest;
import com.leanquiz.modules.economy.chest.dtos.UpdateChestRequest;
import com.leanquiz.modules.economy.chestitem.ChestItemService;
import com.leanquiz.modules.economy.chestitem.dtos.DetailChestItemResponse;

@RestController
@RequestMapping(path = "/chests")
public class ChestController
        extends BaseGenericCrudController<Chest, UUID, SimpleChestResponse, CreateChestRequest, UpdateChestRequest> {

    private final ChestService chestService;
    private final ChestItemService chestItemService;

    public ChestController(ChestService chestService, ChestItemService chestItemService) {
        super(chestService);
        this.chestService = chestService;
        this.chestItemService = chestItemService;
    }

//    @GetMapping("/{chestId}/items")
//    public ApiResponse<List<ChestItemResponse>> getAllChestItems(@PathVariable("chestId") UUID chestId) {
//        ApiResponse response = new ApiResponse<>();
//
//        response.setData(chestItemService.getAllChestItemsByChestId(chestId));
//        return response;
//    }

    @GetMapping("/{chestId}/items")
    public ApiResponse<DetailChestResponse> getAllChestItems(@PathVariable("chestId") UUID chestId) {
        ApiResponse<DetailChestResponse> response = new ApiResponse<>();

        response.setData(chestService.getAllChestItemsByChestId(chestId));
        return response;
    }

    @GetMapping("/{chestId}/items/{chestItemId}")
    public ApiResponse<DetailChestItemResponse> getOneChestItem(
            @PathVariable("chestId") UUID chestId, @PathVariable("chestItemId") UUID chestItemId) {
        ApiResponse response = new ApiResponse<>();

        response.setData(chestItemService.getOneChestItem(chestItemId));
        return response;
    }

    @PostMapping("/{chestId}/items")
    public ApiResponse<DetailChestItemResponse> addOneItemToChest(
            @PathVariable("chestId") UUID chestId, @RequestBody @Valid CreateChestItemRequest createChestItemRequest) {
        ApiResponse response = new ApiResponse<>();

        response.setData(chestItemService.addOneItemToChest(chestId, createChestItemRequest));
        return response;
    }

    @PatchMapping("/{chestId}/items/{chestItemId}")
    public ApiResponse<DetailChestItemResponse> updateOneChestItem(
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
