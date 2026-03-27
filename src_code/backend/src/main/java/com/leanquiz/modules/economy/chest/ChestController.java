package com.leanquiz.modules.economy.chest;

import java.util.UUID;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.leanquiz.common.api.ApiResponse;
import com.leanquiz.common.base.controller.BaseGenericCrudController;
import com.leanquiz.modules.economy.chest.dtos.CreateChestRequest;
import com.leanquiz.modules.economy.chest.dtos.DetailChestResponse;
import com.leanquiz.modules.economy.chest.dtos.SimpleChestResponse;
import com.leanquiz.modules.economy.chest.dtos.UpdateChestRequest;
import com.leanquiz.modules.economy.chestitem.ChestItemService;
import com.leanquiz.modules.economy.chestitem.dtos.CreateChestItemRequest;
import com.leanquiz.modules.economy.chestitem.dtos.DetailChestItemResponse;
import com.leanquiz.modules.economy.chestitem.dtos.UpdateChestItemRequest;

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

    @GetMapping("/{chestId}/items")
    public ResponseEntity<ApiResponse<DetailChestResponse>> getAllChestItems(@PathVariable("chestId") UUID chestId) {
        ApiResponse<DetailChestResponse> response = new ApiResponse<>();
        response.setData(chestService.getAllChestItemsByChestId(chestId));

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{chestId}/items/{chestItemId}")
    public ResponseEntity<ApiResponse<DetailChestItemResponse>> getOneChestItem(
            @PathVariable("chestId") UUID chestId, @PathVariable("chestItemId") UUID chestItemId) {
        ApiResponse<DetailChestItemResponse> response = new ApiResponse<>();
        response.setData(chestItemService.getOneChestItem(chestItemId));

        return ResponseEntity.ok(response);
    }

    @PostMapping("/{chestId}/items")
    public ResponseEntity<ApiResponse<DetailChestItemResponse>> addOneItemToChest(
            @PathVariable("chestId") UUID chestId, @RequestBody @Valid CreateChestItemRequest createChestItemRequest) {
        ApiResponse<DetailChestItemResponse> response = new ApiResponse<>();

        response.setData(chestItemService.addOneItemToChest(chestId, createChestItemRequest));

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{chestId}/items/{chestItemId}")
    public ResponseEntity<ApiResponse<DetailChestItemResponse>> updateOneChestItem(
            @PathVariable("chestId") UUID chestId,
            @PathVariable("chestItemId") UUID chestItemId,
            @RequestBody @Valid UpdateChestItemRequest updateChestItemRequest) {
        ApiResponse<DetailChestItemResponse> response = new ApiResponse<>();

        response.setData(chestItemService.updateOneChestItem(chestId, chestItemId, updateChestItemRequest));

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{chestId}/items/{chestItemId}")
    public ResponseEntity<ApiResponse<Void>> deleteOneItemFromChest(
            @PathVariable("chestId") UUID chestId, @PathVariable("chestItemId") UUID chestItemId) {
        ApiResponse<Void> response = new ApiResponse<>();

        chestItemService.deleteOneItemFromChest(chestId, chestItemId);

        return ResponseEntity.ok(response);
    }
}
