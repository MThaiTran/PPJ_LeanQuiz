package com.leanquiz.modules.economy.item.dtos;

import java.util.UUID;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import org.hibernate.validator.constraints.URL;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateItemRequest {

    @NotBlank(message = "ITEM_NAME_REQUIRED")
    @Size(max = 100, message = "ITEM_NAME_INVALID")
    private String name;

    private String description;

    @NotNull(message = "ITEM_PRICE_REQUIRED")
    @Min(value = 0, message = "ITEM_PRICE_INVALID")
    private Integer price;

    @URL(message = "ITEM_IMAGE_URL_INVALID")
    private String imageUrl;

    @Min(value = 1, message = "ITEM_TIER_INVALID")
    private Integer tier;

    @NotNull(message = "ITEM_ITEM_TYPE_ID_REQUIRED")
    private UUID itemTypeId;
}
