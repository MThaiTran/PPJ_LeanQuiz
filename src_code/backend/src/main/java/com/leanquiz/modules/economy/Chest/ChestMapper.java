package com.leanquiz.modules.economy.Chest;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import com.leanquiz.common.base.mapper.BaseGenericMapper;
import com.leanquiz.modules.economy.Chest.dtos.CreateChestRequest;
import com.leanquiz.modules.economy.Chest.dtos.ChestResponse;
import com.leanquiz.modules.economy.Chest.dtos.UpdateChestRequest;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ChestMapper extends BaseGenericMapper<Chest, CreateChestRequest, UpdateChestRequest, ChestResponse> {}

