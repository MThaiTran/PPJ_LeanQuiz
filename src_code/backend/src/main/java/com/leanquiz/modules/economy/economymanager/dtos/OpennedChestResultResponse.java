package com.leanquiz.modules.economy.economymanager.dtos;

import java.util.Map;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OpennedChestResultResponse {

    private Map<UUID, Integer> droppedItems;
    private int droppedGems;
}
