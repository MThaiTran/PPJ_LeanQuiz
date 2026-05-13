package com.leanquiz.common.base.mapper;

import org.mapstruct.MappingTarget;

public abstract interface BaseGenericMapper<T, CreateRequestDto, UpdateRequestDto, ResponseDto> {

    T toEntity(CreateRequestDto createRequestDto);

    ResponseDto toResponseDto(T entity);

    void updateEntityFromDto(UpdateRequestDto updateRequestDto, @MappingTarget T entity);
}
