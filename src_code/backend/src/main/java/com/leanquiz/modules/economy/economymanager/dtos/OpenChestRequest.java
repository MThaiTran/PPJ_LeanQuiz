package com.leanquiz.modules.economy.economymanager.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@AllArgsConstructor
@Data
@Builder
public class OpenChestRequest {
    private UUID userId;
    private UUID chestId;
}
