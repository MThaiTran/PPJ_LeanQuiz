package com.leanquiz.modules.economy.Item.dtos;

import java.util.UUID;

import com.leanquiz.common.base.BaseEntity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ItemResponse extends BaseEntity { // Inherit common fields like id, createdAt, updatedAt from BaseEntity
    private String name;
    private String description;
    private int price;
    private String imageUrl;
    private int tier;
    private UUID itemTypeId;
}
