package com.leanquiz.modules.economy.Item.dtos;

import java.util.UUID;

import jakarta.validation.constraints.Min;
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
public class UpdateItemRequest {

    @Size(min = 1, max = 100, message = "ITEM_NAME_INVALID")
    private String name;

    private String description;

    @Min(value = 0, message = "ITEM_PRICE_INVALID")
    private Integer price;

    @URL(message = "ITEM_IMAGE_URL_INVALID")
    private String imageUrl;

    @Min(value = 1, message = "ITEM_TIER_INVALID")
    private Integer tier;

    private UUID itemTypeId;
}
