package com.leanquiz.modules.economy.chest.dtos;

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
public class SummaryChestResponse {
    private UUID id;
    private Timestamp createdAt;
    private Timestamp updatedAt;
    private String name;
    private String description;
    private int price;
    private int totalDropQuantity;
    private String status;
}
