package com.leanquiz.modules.economy.economymanager.dtos;

import java.util.UUID;

import jakarta.validation.constraints.NotNull;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class OpenChestRequest {

    @NotNull(message = "USER_ID_REQUIRED")
    private UUID userId;

    @NotNull(message = "CHEST_ID_REQUIRED")
    private UUID chestId;
}
