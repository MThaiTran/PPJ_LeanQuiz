package com.leanquiz.modules.economy.ItemType.dtos;

import jakarta.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateItemTypeRequest {

    @Size(min = 1, max = 100, message = "ITEM_TYPE_NAME_INVALID")
    private String name;
}

