package com.leanquiz.modules.economy.economymanager.dtos;

import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@AllArgsConstructor
@Data
@Builder
public class OpenChestRequest {
    private UUID userId;
    private UUID chestId;
}
