package com.leanquiz.modules.economy.useritem;

import java.util.List;
import java.util.UUID;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import com.leanquiz.common.api.ApiResponse;
import com.leanquiz.modules.economy.useritem.dtos.UseItemRequest;
import com.leanquiz.modules.economy.useritem.dtos.UserItemResponse;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping(path = "/users/{userId}/items")
@AllArgsConstructor
public class UserItemController {
    private final UserItemService userItemService;

    @GetMapping()
    public ApiResponse<List<UserItemResponse>> getUserItems(@PathVariable UUID userId) {
        ApiResponse response = new ApiResponse<>();
        response.setData(userItemService.getAllByUserId(userId));

        return response;
    }

    @PostMapping()
    public ApiResponse<UserItemResponse> useOneItem(
            @PathVariable UUID userId, @RequestBody @Valid UseItemRequest useItemRequest) {
        ApiResponse response = new ApiResponse<>();

        UserItemResponse data = userItemService.updateUserItemQuantity(userId, useItemRequest);
        if (data == null) {
            response.setCode(400);
            response.setMessage("Failed to use item. Please check if the user has enough quantity of the item.");
        } else {
            response.setData(data);
        }

        return response;
    }
}
