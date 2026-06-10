package com.leanquiz.modules.economy.chest.dtos;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

import com.leanquiz.modules.economy.chestitem.dtos.HandleChestItemRequest;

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

    @Min(value = 1, message = "CHEST_TOTAL_DROP_QTY_INVALID")
    private Integer totalDropQuantity;

    @Min(value = 0, message = "CHEST_PRICE_INVALID")
    private Integer price;

    @Valid
    private List<HandleChestItemRequest> chestItemList;
}
