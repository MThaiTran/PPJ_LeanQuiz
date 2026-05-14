package com.leanquiz.modules.economy.item;

import java.util.UUID;

import jakarta.validation.Valid;

import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.leanquiz.common.api.ApiResponse;
import com.leanquiz.modules.economy.item.dtos.*;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(path = "/items")
@RequiredArgsConstructor
public class ItemController {

    private final ItemService itemService;

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<?>> search(ItemFilter itemFilter, @ParameterObject Pageable pageable) {
        ApiResponse<Page<SummaryItemResponse>> response = new ApiResponse<>();
        response.setData(itemService.getAll(pageable));

        return ResponseEntity.ok(response);
    }

    @GetMapping()
    public ResponseEntity<ApiResponse<?>> getAll(@ParameterObject Pageable pageable) {
        ApiResponse<Page<SummaryItemResponse>> response = new ApiResponse<>();
        response.setData(itemService.getAll(pageable));

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> getOne(@PathVariable("id") UUID id) {
        ApiResponse<ItemResponse> response = new ApiResponse<>();
        response.setData(itemService.getOne(id));

        return ResponseEntity.ok(response);
    }

    @PostMapping()
    public ResponseEntity<ApiResponse<?>> createOne(@RequestBody @Valid CreateItemRequest createItemRequest) {
        ApiResponse<SummaryItemResponse> response = new ApiResponse<>();
        response.setData(itemService.createOne(createItemRequest));

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> updateOne(
            @PathVariable("id") UUID id, @RequestBody @Valid UpdateItemRequest updateItemRequest) {
        ApiResponse<SummaryItemResponse> response = new ApiResponse<>();
        response.setData(itemService.updateOne(id, updateItemRequest));

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> deleteOne(@PathVariable("id") UUID id) {
        ApiResponse<Void> response = new ApiResponse<>();
        itemService.deleteOne(id);

        return ResponseEntity.ok(response);
    }
}
