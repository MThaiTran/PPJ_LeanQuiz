package com.leanquiz.modules.economy.economymanager;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.leanquiz.common.api.ApiResponse;
import com.leanquiz.modules.economy.economymanager.dtos.OpenChestRequest;
import com.leanquiz.modules.economy.economymanager.dtos.OpenedChestResultResponse;

import lombok.AllArgsConstructor;

@RequestMapping(path = "/economy-manager")
@RestController
@AllArgsConstructor
public class EconomyManagerController {
    private final EconomyManagerService economyManagerService;

    @PostMapping("/open-chest")
    public ResponseEntity<ApiResponse<OpenedChestResultResponse>> openChest(
            @RequestBody @Valid OpenChestRequest openChestRequest) {
        ApiResponse<OpenedChestResultResponse> response = new ApiResponse<>();

        response.setData(economyManagerService.openOneChest(openChestRequest));
        return ResponseEntity.ok(response);
    }
}
