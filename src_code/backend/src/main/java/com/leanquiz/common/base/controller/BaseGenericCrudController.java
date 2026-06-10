package com.leanquiz.common.base.controller;

import jakarta.validation.Valid;

import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.leanquiz.common.api.ApiResponse;
import com.leanquiz.common.base.service.BaseGenericCrudService;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public abstract class BaseGenericCrudController<T, ID, ResponseDto, CreateRequestDto, UpdateRequestDto> {

    protected final BaseGenericCrudService<T, ID, ResponseDto, CreateRequestDto, UpdateRequestDto> service;

    @PostMapping()
    public ResponseEntity<ApiResponse<ResponseDto>> createOne(@RequestBody @Valid CreateRequestDto createRequestDto) {
        ApiResponse<ResponseDto> response = new ApiResponse<>();
        response.setData(service.createOne(createRequestDto));

        return ResponseEntity.ok(response);
    }

    @GetMapping()
    public ResponseEntity<ApiResponse<?>> getAll(@ParameterObject Pageable pageable) {
        ApiResponse<Page<ResponseDto>> response = new ApiResponse<>();
        response.setData(service.getAll(pageable));

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ResponseDto>> getOne(@PathVariable ID id) {
        ApiResponse<ResponseDto> response = new ApiResponse<>();
        response.setData(service.getOne(id));

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<ResponseDto>> updateOne(
            @PathVariable ID id, @RequestBody @Valid UpdateRequestDto updateRequestDto) {
        ApiResponse<ResponseDto> response = new ApiResponse<>();
        response.setData(service.updateOne(id, updateRequestDto));

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteOne(@PathVariable ID id) {
        ApiResponse<Void> response = new ApiResponse<>();
        service.deleteOne(id);

        return ResponseEntity.ok(response);
    }
}
