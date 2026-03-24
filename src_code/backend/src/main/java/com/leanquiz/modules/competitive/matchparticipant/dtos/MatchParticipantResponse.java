package com.leanquiz.modules.competitive.matchparticipant.dtos;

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
public class MatchParticipantResponse {
    private UUID id;
    private Timestamp createdAt;
    private Timestamp updatedAt;
    private UUID matchRoomId;
    private UUID userId;
    private int score;
    private int rankPosition;
    private int eloChange;
}

