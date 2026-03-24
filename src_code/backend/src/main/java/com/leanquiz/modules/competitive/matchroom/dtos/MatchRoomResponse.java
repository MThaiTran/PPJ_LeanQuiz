package com.leanquiz.modules.competitive.matchroom.dtos;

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
public class MatchRoomResponse {
    private UUID id;
    private Timestamp createdAt;
    private Timestamp updatedAt;
    private UUID matchModeId;
    private Timestamp startTime;
    private String roomStatus;
    private String roomId;
}

