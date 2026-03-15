package com.leanquiz.modules.economy.ChestItem.dtos;

import java.sql.Timestamp;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ChestItemResponse {
    private UUID id;
    private Timestamp createdAt;
    private Timestamp updatedAt;
    private UUID chestId;
    private UUID itemId;
    private Double dropRate;
    private Integer minDropQuantity;
    private Integer maxDropQuantity;
}

