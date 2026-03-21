package com.leanquiz.modules.economy.useritem.dtos;

import java.util.UUID;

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
public class CreateUserItemRequest {

    @NotNull(message = "USER_ITEM_USER_ID_REQUIRED")
    private UUID userId;

    @NotNull(message = "USER_ITEM_ITEM_ID_REQUIRED")
    private UUID itemId;

    @NotNull(message = "USER_ITEM_QUANTITY_REQUIRED")
    @Min(value = 0, message = "USER_ITEM_QUANTITY_INVALID")
    private Integer quantity;

    @Builder.Default
    private Boolean isEquipped = false;
}
