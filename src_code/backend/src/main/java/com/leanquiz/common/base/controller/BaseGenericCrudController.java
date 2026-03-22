package com.leanquiz.common.base.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import com.leanquiz.common.api.ApiResponse;
import com.leanquiz.common.base.service.BaseGenericCrudService;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public abstract class BaseGenericCrudController<T, ID, ResponseDto, CreateRequestDto, UpdateRequestDto> {

    protected final BaseGenericCrudService<T, ID, ResponseDto, CreateRequestDto, UpdateRequestDto> service;

    @PostMapping()
    public ApiResponse<ResponseDto> createOne(@RequestBody @Valid CreateRequestDto createRequestDto) {
        ApiResponse<ResponseDto> response = new ApiResponse<>();
        response.setData(service.createOne(createRequestDto));
        return response;
    }

    @GetMapping()
    public ApiResponse<List<ResponseDto>> getAll() {
        ApiResponse<List<ResponseDto>> response = new ApiResponse<>();
        response.setData(service.getAll());
        return response;
    }

    @GetMapping("/{id}")
    public ApiResponse<ResponseDto> getOne(@PathVariable ID id) {
        ApiResponse<ResponseDto> response = new ApiResponse<>();
        response.setData(service.getOne(id));
        return response;
    }

    @PatchMapping("/{id}")
    public ApiResponse<ResponseDto> updateOne(
            @PathVariable ID id, @RequestBody @Valid UpdateRequestDto updateRequestDto) {
        ApiResponse<ResponseDto> response = new ApiResponse<>();
        response.setData(service.updateOne(id, updateRequestDto));
        return response;
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteOne(@PathVariable ID id) {
        ApiResponse<Void> response = new ApiResponse<>();
        service.deleteOne(id);
        return response;
    }
}
