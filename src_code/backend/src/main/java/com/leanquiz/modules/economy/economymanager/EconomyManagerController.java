package com.leanquiz.modules.economy.economymanager;

import org.springframework.web.bind.annotation.*;

import com.leanquiz.common.api.ApiResponse;
import com.leanquiz.modules.economy.economymanager.dtos.OpenChestRequest;
import com.leanquiz.modules.economy.economymanager.dtos.OpennedChestResultResponse;

import lombok.AllArgsConstructor;

@RequestMapping(path = "economy-manager")
@RestController
@AllArgsConstructor
public class EconomyManagerController {
    private final EconomyManagerService economyManagerService;

    @PostMapping("/open-chest")
    public ApiResponse<OpennedChestResultResponse> openChest(@RequestBody OpenChestRequest openChestRequest) {
        ApiResponse response = new ApiResponse<>();

        response.setData(economyManagerService.openOneChest(openChestRequest));
        return response;
    }
}
