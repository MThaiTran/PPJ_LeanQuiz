package com.leanquiz.modules.economy.UserItem.dtos;

import jakarta.validation.constraints.Min;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateUserItemRequest {

    private java.util.UUID userId;

    private java.util.UUID itemId;

    @Min(value = 0, message = "USER_ITEM_QUANTITY_INVALID")
    private Integer quantity;

    private Boolean isEquipped;
}

