package com.leanquiz.modules.economy.item.dtos;

import java.sql.Timestamp;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.leanquiz.modules.economy.itemtype.ItemType;
import com.leanquiz.modules.economy.itemtype.dtos.ItemTypeResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ItemResponse {
    private UUID id;
    private Timestamp createdAt;
    private Timestamp updatedAt;
    private String name;
    private String description;
    private int price;
    private String imageUrl;
    private int tier;
    private ItemTypeResponse itemType;
}
