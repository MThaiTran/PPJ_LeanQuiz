package com.leanquiz.modules.economy.Chest;

import java.util.UUID;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.leanquiz.common.base.controller.BaseGenericCrudController;
import com.leanquiz.modules.economy.Chest.dtos.CreateChestRequest;
import com.leanquiz.modules.economy.Chest.dtos.ChestResponse;
import com.leanquiz.modules.economy.Chest.dtos.UpdateChestRequest;

@RestController
@RequestMapping(path = "/chests")
public class ChestController extends BaseGenericCrudController<Chest, UUID, ChestResponse, CreateChestRequest, UpdateChestRequest> {

    public ChestController(ChestService service) {
        super(service);
    }
}

