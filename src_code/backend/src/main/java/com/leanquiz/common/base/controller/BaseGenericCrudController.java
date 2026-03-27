package com.leanquiz.common.base.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.leanquiz.common.api.ApiResponse;
import com.leanquiz.common.base.service.BaseGenericCrudService;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public abstract class BaseGenericCrudController<T, ID, SimpleResponseDto, CreateRequestDto, UpdateRequestDto> {

    protected final BaseGenericCrudService<T, ID, SimpleResponseDto, CreateRequestDto, UpdateRequestDto> service;

    @PostMapping()
    public ResponseEntity<ApiResponse<SimpleResponseDto>> createOne(
            @RequestBody @Valid CreateRequestDto createRequestDto) {
        ApiResponse<SimpleResponseDto> response = new ApiResponse<>();
        response.setData(service.createOne(createRequestDto));

        return ResponseEntity.ok(response);
    }

    @GetMapping()
    public ResponseEntity<ApiResponse<List<SimpleResponseDto>>> getAll() {
        ApiResponse<List<SimpleResponseDto>> response = new ApiResponse<>();
        response.setData(service.getAll());

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<SimpleResponseDto>> getOne(@PathVariable ID id) {
        ApiResponse<SimpleResponseDto> response = new ApiResponse<>();
        response.setData(service.getOne(id));

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<SimpleResponseDto>> updateOne(
            @PathVariable ID id, @RequestBody @Valid UpdateRequestDto updateRequestDto) {
        ApiResponse<SimpleResponseDto> response = new ApiResponse<>();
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
