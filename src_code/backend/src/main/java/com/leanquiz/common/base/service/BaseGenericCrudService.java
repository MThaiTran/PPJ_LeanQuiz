package com.leanquiz.common.base.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface BaseGenericCrudService<T, ID, ResponseDto, CreateRequestDto, UpdateRequestDto> {
    //    ErrorCode getEntityNotFoundErrorCode();

    ResponseDto createOne(CreateRequestDto createRequestDto);

    ResponseDto getOne(ID id);

    Page<ResponseDto> getAll(Pageable pageable);

    ResponseDto updateOne(ID id, UpdateRequestDto updateRequestDto);

    void deleteOne(ID id);
}
