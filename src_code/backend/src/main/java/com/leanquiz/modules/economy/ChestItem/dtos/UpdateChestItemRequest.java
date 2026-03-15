package com.leanquiz.modules.economy.ChestItem.dtos;

import java.util.UUID;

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

    private UUID chestId;

    private UUID itemId;

    private Double dropRate;

    @Min(value = 0, message = "CHEST_ITEM_MIN_DROP_QTY_INVALID")
    private Integer minDropQuantity;

    @Min(value = 0, message = "CHEST_ITEM_MAX_DROP_QTY_INVALID")
    private Integer maxDropQuantity;
}

