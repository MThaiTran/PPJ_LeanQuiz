package com.leanquiz.modules.economy.useritem;

import java.util.List;
import java.util.UUID;

import com.leanquiz.modules.economy.useritem.dtos.DetailUserItemResponse;
import com.leanquiz.modules.mock.user.DetailUserResponse;
import com.leanquiz.modules.mock.user.UserService;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import com.leanquiz.common.api.ApiResponse;
import com.leanquiz.modules.economy.useritem.dtos.UseItemRequest;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping(path = "/users/{userId}/items")
@AllArgsConstructor
public class UserItemController {
    private final UserItemService userItemService;
    private final UserService userService;

    @GetMapping()
    public ApiResponse<DetailUserResponse> getUserItemsByUserId(@PathVariable UUID userId) {
        ApiResponse response = new ApiResponse<>();
        response.setData(userService.getUserItemsByUserId(userId));

        return response;
    }

    @PostMapping()
    public ApiResponse<DetailUserItemResponse> useOneItem(
            @PathVariable UUID userId, @RequestBody @Valid UseItemRequest useItemRequest) {
        ApiResponse response = new ApiResponse<>();

        response.setData(userItemService.updateUserItemQuantity(userId, useItemRequest));

        return response;
    }
}
