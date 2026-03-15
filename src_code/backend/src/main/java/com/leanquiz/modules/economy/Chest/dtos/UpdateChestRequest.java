package com.leanquiz.modules.economy.Chest.dtos;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateChestRequest {

    @Size(min = 1, max = 100, message = "CHEST_NAME_INVALID")
    private String name;

    private String description;

    @Min(value = 0, message = "CHEST_PRICE_INVALID")
    private Integer price;
}

