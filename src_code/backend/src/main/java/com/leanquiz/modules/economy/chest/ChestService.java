package com.leanquiz.modules.economy.chest;

import java.util.UUID;

import com.leanquiz.modules.economy.chest.dtos.DetailChestResponse;

public interface ChestService {

    DetailChestResponse getAllChestItemsByChestId(UUID chestId);
}
