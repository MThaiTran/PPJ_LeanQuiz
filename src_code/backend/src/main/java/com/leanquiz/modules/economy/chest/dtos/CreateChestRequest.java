package com.leanquiz.modules.economy.chest.dtos;

import jakarta.validation.constraints.*;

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

    @NotNull(message = "CHEST_TOTAL_DROP_QTY_REQUIRED")
    @Min(value = 1, message = "CHEST_TOTAL_DROP_QTY_INVALID")
    private Integer totalDropQuantity;

    @NotNull(message = "CHEST_PRICE_REQUIRED")
    @Min(value = 0, message = "CHEST_PRICE_INVALID")
    private Integer price;
}
