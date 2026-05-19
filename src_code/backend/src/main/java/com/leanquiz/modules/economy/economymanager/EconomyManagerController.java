package com.leanquiz.modules.economy.economymanager;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.leanquiz.common.api.ApiResponse;
import com.leanquiz.modules.economy.economymanager.dtos.OpenChestRequest;
import com.leanquiz.modules.economy.economymanager.dtos.OpenedChestResultResponse;

import lombok.AllArgsConstructor;

@RequestMapping()
@RestController
@AllArgsConstructor
public class EconomyManagerController {
    private final EconomyManagerService economyManagerService;

    @PostMapping("/open-chest")
    public ResponseEntity<ApiResponse<?>> openChest(
            @RequestBody @Valid OpenChestRequest openChestRequest) {
        ApiResponse<OpenedChestResultResponse> response = new ApiResponse<>();

        response.setData(economyManagerService.openOneChest(openChestRequest));
        return ResponseEntity.ok(response);
    }

    @GetMapping("/payment-test")
    public ResponseEntity<ApiResponse<?>> paymentTest() {
        ApiResponse<String> response = new ApiResponse<>();
        response.setData("Payment test successful!");
        return ResponseEntity.ok(response);
    }

}
