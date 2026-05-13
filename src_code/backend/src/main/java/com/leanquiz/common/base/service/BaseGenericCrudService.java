package com.leanquiz.common.base.service;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.leanquiz.common.base.mapper.BaseGenericMapper;
import com.leanquiz.common.exception.AppException;
import com.leanquiz.common.exception.ErrorCode;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public abstract class BaseGenericCrudService<T, ID, ResponseDto, CreateRequestDto, UpdateRequestDto> {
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

    public List<ResponseDto> getAll() {
        return repository.findAll().stream().map(mapper::toResponseDto).toList();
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
