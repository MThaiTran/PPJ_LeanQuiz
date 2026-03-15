package com.leanquiz.modules.economy.Chest.dtos;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateChestRequest {

    @NotBlank(message = "CHEST_NAME_REQUIRED")
    @Size(max = 100, message = "CHEST_NAME_INVALID")
    private String name;

    private String description;

    @NotNull(message = "CHEST_PRICE_REQUIRED")
    @Min(value = 0, message = "CHEST_PRICE_INVALID")
    private Integer price;
}

