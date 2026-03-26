package com.leanquiz.modules.economy.item.dtos;

import com.leanquiz.modules.economy.itemtype.dtos.SimpleItemTypeResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SimpleItemResponse {
    private UUID id;
    private Timestamp createdAt;
    private Timestamp updatedAt;
    private String name;
    private String description;
    private int price;
    private String imageUrl;
    private int tier;
}
