package com.leanquiz.modules.economy.useritem.dtos;

import java.sql.Timestamp;
import java.util.UUID;

import com.leanquiz.modules.economy.item.dtos.SummaryItemResponse;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DetailUserItemResponse {
    private UUID id;
    private Timestamp createdAt;
    private Timestamp updatedAt;
    //    private UUID userId; // This field is waited to be joined with User table
    private SummaryItemResponse item;
    private Integer quantity;
    private boolean isEquipped;
}
