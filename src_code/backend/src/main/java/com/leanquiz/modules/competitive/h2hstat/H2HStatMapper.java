package com.leanquiz.modules.competitive.h2hstat;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.leanquiz.common.base.mapper.BaseGenericMapper;
import com.leanquiz.modules.competitive.h2hstat.dtos.CreateH2HStatRequest;
import com.leanquiz.modules.competitive.h2hstat.dtos.H2HStatResponse;
import com.leanquiz.modules.competitive.h2hstat.dtos.UpdateH2HStatRequest;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface H2HStatMapper extends BaseGenericMapper<
        H2HStat, CreateH2HStatRequest, UpdateH2HStatRequest, H2HStatResponse> {}

