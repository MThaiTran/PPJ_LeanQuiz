package com.leanquiz.modules.economy.useritem.dtos;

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
public class UpdateUserItemRequest {

    private UUID userId;

    private UUID itemId;

    @Min(value = 1, message = "USER_ITEM_QUANTITY_INVALID")
    private Integer quantity;
}
