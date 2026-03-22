package com.leanquiz.modules.economy.chestitem.dtos;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateChestItemRequest {

    @DecimalMax(value = "1.0", message = "CHEST_ITEM_DROP_RATE_INVALID")
    @DecimalMin(value = "0.0", message = "CHEST_ITEM_DROP_RATE_INVALID")
    private Double dropRate;

    @Min(value = 0, message = "CHEST_ITEM_MIN_DROP_QTY_INVALID")
    private Integer minDropQuantity;

    @Min(value = 1, message = "CHEST_ITEM_MAX_DROP_QTY_INVALID")
    private Integer maxDropQuantity;
}
