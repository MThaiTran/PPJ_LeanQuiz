package com.leanquiz.modules.economy.economymanager.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OpennedChestResultResponse {

    private Map<UUID, Integer> droppedItems;
    private int droppedGems;
}
