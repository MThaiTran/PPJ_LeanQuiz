package com.leanquiz.modules.economy.ItemType.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateItemTypeRequest {

    @NotBlank(message = "ITEM_TYPE_NAME_REQUIRED")
    @Size(max = 100, message = "ITEM_TYPE_NAME_INVALID")
    private String name;
}

