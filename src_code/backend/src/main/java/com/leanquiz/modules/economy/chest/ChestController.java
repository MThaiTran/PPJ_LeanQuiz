package com.leanquiz.modules.economy.chest;

import java.util.UUID;

import jakarta.validation.Valid;

import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.leanquiz.common.api.ApiResponse;
import com.leanquiz.modules.economy.chest.dtos.ChestResponse;
import com.leanquiz.modules.economy.chest.dtos.CreateChestRequest;
import com.leanquiz.modules.economy.chest.dtos.SummaryChestResponse;
import com.leanquiz.modules.economy.chest.dtos.UpdateChestRequest;
import com.leanquiz.modules.economy.chestitem.ChestItemService;
import com.leanquiz.modules.economy.chestitem.dtos.ChestItemResponse;
import com.leanquiz.modules.economy.chestitem.dtos.HandleMultipleChestItemRequest;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(path = "/chests")
@RequiredArgsConstructor
public class ChestController {

    private final ChestService chestService;
    private final ChestItemService chestItemService;

    @GetMapping()
    public ResponseEntity<ApiResponse<?>> getAll(@ParameterObject Pageable pageable) {
        ApiResponse<Page<SummaryChestResponse>> response = new ApiResponse<>();
        response.setData(chestService.getAll(pageable));

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{chestId}")
    public ResponseEntity<ApiResponse<?>> getOne(@PathVariable("chestId") UUID chestId) {
        ApiResponse<ChestResponse> response = new ApiResponse<>();
        response.setData(chestService.getOne(chestId));

        return ResponseEntity.ok(response);
    }

    @PostMapping()
    public ResponseEntity<ApiResponse<?>> createOne(@RequestBody @Valid CreateChestRequest createChestRequest) {
        ApiResponse<ChestResponse> response = new ApiResponse<>();
        response.setData(chestService.createOne(createChestRequest));

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{chestId}")
    public ResponseEntity<ApiResponse<?>> updateOne(
            @PathVariable("chestId") UUID chestId, @RequestBody @Valid UpdateChestRequest updateChestRequest) {
        ApiResponse<ChestResponse> response = new ApiResponse<>();
        response.setData(chestService.updateOne(chestId, updateChestRequest));

        return ResponseEntity.ok(response);
    }

    @PostMapping("/{chestId}/items")
    public ResponseEntity<ApiResponse<?>> addMultipleChestItems(
            @PathVariable("chestId") UUID chestId,
            @RequestBody @Valid HandleMultipleChestItemRequest handleMultipleChestItemRequest) {
        ApiResponse<ChestItemResponse> response = new ApiResponse<>();

        chestItemService.addMultipleChestItems(chestId, handleMultipleChestItemRequest.getChestItems());

        return ResponseEntity.ok(response); // For simplicity, we return an empty response.
    }

    @PatchMapping("/{chestId}/items")
    public ResponseEntity<ApiResponse<?>> updateMultipleChestItems(
            @PathVariable("chestId") UUID chestId,
            @RequestBody @Valid HandleMultipleChestItemRequest handleMultipleChestItemRequest) {
        ApiResponse<ChestItemResponse> response = new ApiResponse<>();

        chestItemService.updateMultipleChestItems(chestId, handleMultipleChestItemRequest.getChestItems());

        return ResponseEntity.ok(response); // For simplicity, we return an empty response.
    }

    @DeleteMapping("/{chestId}/items")
    public ResponseEntity<ApiResponse<?>> deleteMultipleChestItems(
            @PathVariable("chestId") UUID chestId,
            @RequestBody @Valid HandleMultipleChestItemRequest handleMultipleChestItemRequest) {
        ApiResponse<Void> response = new ApiResponse<>();

        chestItemService.deleteMultipleChestItems(chestId, handleMultipleChestItemRequest.getChestItems());

        return ResponseEntity.ok(response);
    }
}
