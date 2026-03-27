package com.leanquiz.modules.economy.useritem;

import java.util.UUID;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.leanquiz.common.api.ApiResponse;
import com.leanquiz.modules.economy.useritem.dtos.DetailUserItemResponse;
import com.leanquiz.modules.economy.useritem.dtos.UseItemRequest;
import com.leanquiz.modules.mock.user.DetailUserResponse;
import com.leanquiz.modules.mock.user.UserService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping(path = "/users/{userId}/items")
@AllArgsConstructor
public class UserItemController {
    private final UserItemService userItemService;
    private final UserService userService;

    @GetMapping()
    public ResponseEntity<ApiResponse<DetailUserResponse>> getUserItemsByUserId(@PathVariable UUID userId) {
        ApiResponse<DetailUserResponse> response = new ApiResponse<>();
        response.setData(userService.getUserItemsByUserId(userId));

        return ResponseEntity.ok(response);
    }

    @PostMapping()
    public ResponseEntity<ApiResponse<DetailUserItemResponse>> useOneItem(
            @PathVariable UUID userId, @RequestBody @Valid UseItemRequest useItemRequest) {
        ApiResponse<DetailUserItemResponse> response = new ApiResponse<>();

        response.setData(userItemService.updateUserItemQuantity(userId, useItemRequest));

        return ResponseEntity.ok(response);
    }
}
