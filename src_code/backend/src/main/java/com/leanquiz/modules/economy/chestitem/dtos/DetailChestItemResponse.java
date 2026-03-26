package com.leanquiz.modules.economy.chestitem.dtos;

import java.sql.Timestamp;
import java.util.UUID;

import com.leanquiz.modules.economy.item.dtos.DetailItemResponse;
import com.leanquiz.modules.economy.item.dtos.SimpleItemResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DetailChestItemResponse {
private UUID id;
    private Timestamp createdAt;
    private Timestamp updatedAt;
    private SimpleItemResponse item;
    private Double dropRate;
    private Integer minDropQuantity;
    private Integer maxDropQuantity;
}
