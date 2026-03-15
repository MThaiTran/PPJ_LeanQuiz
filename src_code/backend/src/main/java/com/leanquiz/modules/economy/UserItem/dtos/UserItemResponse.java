package com.leanquiz.modules.economy.UserItem.dtos;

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
public class UserItemResponse {
    private UUID id;
    private Timestamp createdAt;
    private Timestamp updatedAt;
    private UUID userId;
    private UUID itemId;
    private Integer quantity;
    private boolean isEquipped;
}

