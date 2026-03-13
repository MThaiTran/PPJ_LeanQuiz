package com.leanquiz.modules.economy.Item;

import java.util.List;
import java.util.UUID;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import com.leanquiz.common.api.ApiResponse;
import com.leanquiz.modules.economy.Item.dtos.CreateItemRequest;
import com.leanquiz.modules.economy.Item.dtos.ItemResponse;
import com.leanquiz.modules.economy.Item.dtos.UpdateItemRequest;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping(path = "/items")
@AllArgsConstructor
public class ItemController {

    private final ItemService itemService;

    @PostMapping()
    public ApiResponse<ItemResponse> createItem(@RequestBody @Valid CreateItemRequest createItemRequest) {
        ApiResponse<ItemResponse> response = new ApiResponse<>();
        itemService.createItem(createItemRequest);
        return response;
    }

    @GetMapping()
    public ApiResponse<List<ItemResponse>> getItems() {
        ApiResponse<List<ItemResponse>> response = new ApiResponse<>();
        response.setData(itemService.getItems());
        return response;
    }

    @GetMapping("/{id}")
    public ApiResponse<ItemResponse> getItem(@PathVariable UUID id) {
        ApiResponse<ItemResponse> response = new ApiResponse<>();
        response.setData(itemService.getItem(id));
        return response;
    }

    @PatchMapping("/{id}")
    public ApiResponse<ItemResponse> updateItem(
            @PathVariable UUID id, @RequestBody @Valid UpdateItemRequest updateItemRequest) {
        ApiResponse<ItemResponse> response = new ApiResponse<>();
        response.setData(itemService.updateItem(id, updateItemRequest));
        return response;
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteItem(@PathVariable UUID id) {
        ApiResponse<Void> response = new ApiResponse<>();
        itemService.deleteItem(id);
        return response;
    }
}
