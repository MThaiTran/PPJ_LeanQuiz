package com.leanquiz.modules.economy.economymanager;

import com.leanquiz.modules.economy.economymanager.dtos.OpenChestRequest;
import com.leanquiz.modules.economy.economymanager.dtos.OpenedChestResultResponse;

public interface EconomyManagerService {

    OpenedChestResultResponse openOneChest(OpenChestRequest openChestRequest);
}
