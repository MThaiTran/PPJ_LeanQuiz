package com.leanquiz.modules.economy.economymanager;

import com.leanquiz.modules.economy.economymanager.dtos.OpenChestRequest;
import com.leanquiz.modules.economy.economymanager.dtos.OpenedChestResultResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public interface EconomyManagerService {

    OpenedChestResultResponse openOneChest(OpenChestRequest openChestRequest);
}
