package com.leanquiz.common.base.service.impl;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.leanquiz.common.base.mapper.BaseGenericMapper;
import com.leanquiz.common.base.service.BaseGenericCrudService;
import com.leanquiz.common.exception.AppException;
import com.leanquiz.common.exception.ErrorCode;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public abstract class BaseGenericCrudServiceImpl<T, ID, ResponseDto, CreateRequestDto, UpdateRequestDto>
        implements BaseGenericCrudService<T, ID, ResponseDto, CreateRequestDto, UpdateRequestDto> {

    protected final JpaRepository<T, ID> repository;
    protected final BaseGenericMapper<T, CreateRequestDto, UpdateRequestDto, ResponseDto> mapper;

    protected abstract ErrorCode getEntityNotFoundErrorCode();

    public ResponseDto createOne(CreateRequestDto createRequestDto) {
        T entity = mapper.toEntity(createRequestDto);

        entity = repository.save(entity);
        return mapper.toResponseDto(entity);
    }

    public ResponseDto getOne(ID id) {
        T entity = repository.findById(id).orElseThrow(() -> new AppException(getEntityNotFoundErrorCode()));
        return mapper.toResponseDto(entity);
    }

    public Page<ResponseDto> getAll(Pageable pageable) {
        Page<T> res = repository.findAll(pageable);
        //        res.getContent().stream().map(mapper::toResponseDto);

        //        return repository.findAll().stream().map(mapper::toResponseDto).toList();
        return res.map(mapper::toResponseDto);
    }

    public ResponseDto updateOne(ID id, UpdateRequestDto updateRequestDto) {
        T entity = repository.findById(id).orElseThrow(() -> new AppException(getEntityNotFoundErrorCode()));

        mapper.updateEntityFromDto(updateRequestDto, entity);

        entity = repository.save(entity);
        return mapper.toResponseDto(entity);
    }

    public void deleteOne(ID id) {
        repository.deleteById(id);
    }
}
