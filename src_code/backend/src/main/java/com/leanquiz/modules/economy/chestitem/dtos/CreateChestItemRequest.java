package com.leanquiz.modules.economy.chestitem.dtos;

import java.util.UUID;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateChestItemRequest {

    //    @NotNull(message = "CHEST_ITEM_CHEST_ID_REQUIRED")
    private UUID chestId;

    @NotNull(message = "CHEST_ITEM_ITEM_ID_REQUIRED")
    private UUID itemId;

    @NotNull(message = "CHEST_ITEM_DROP_RATE_REQUIRED")
    @DecimalMax(value = "1.0", message = "CHEST_ITEM_DROP_RATE_INVALID")
    private Double dropRate;

    @Min(value = 0, message = "CHEST_ITEM_MIN_DROP_QTY_INVALID")
    private Integer minDropQuantity;

    @Min(value = 0, message = "CHEST_ITEM_MAX_DROP_QTY_INVALID")
    private Integer maxDropQuantity;
}
