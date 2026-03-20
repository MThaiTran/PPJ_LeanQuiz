package com.leanquiz.modules.economy.useritem;

import java.util.UUID;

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
    public ApiResponse<UserItemResponse> getUserItems(@PathVariable UUID userId) {
        ApiResponse response = new ApiResponse<>();
        response.setData(userItemService.getAllByUserId(userId));

        return response;
    }

    @PostMapping()
    public ApiResponse<UserItemResponse> userOneItem(
            @PathVariable UUID userId, @RequestBody UseItemRequest useItemRequest) {
        ApiResponse response = new ApiResponse<>();
        response.setData(userItemService.updateUserItemQuantity(userId, useItemRequest));

        return response;
    }
}
