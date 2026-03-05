package com.leanquiz.modules.economy.Item;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.leanquiz.common.api.ApiResponse;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping(path = "/items")
@AllArgsConstructor
public class ItemController {

    private final ItemService itemService;

    @PostMapping()
    public ApiResponse<Item> createItem() {
        ApiResponse<Item> response = new ApiResponse<>();
        return response;
    }

    @GetMapping()
    public ApiResponse<List<Item>> getItems() {
        ApiResponse<List<Item>> response = new ApiResponse<>();
        response.setData(itemService.getItems());
        return response;
    }

    @GetMapping("/{id}")
    public ApiResponse<Item> getItem(@PathVariable String id) {
        ApiResponse<Item> response = new ApiResponse<>();
        response.setData(itemService.getItem(id));
        return response;
    }
}
