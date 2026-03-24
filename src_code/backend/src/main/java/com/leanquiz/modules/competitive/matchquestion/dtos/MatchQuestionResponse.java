package com.leanquiz.modules.competitive.matchquestion.dtos;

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
public class MatchQuestionResponse {
    private UUID id;
    private Timestamp createdAt;
    private Timestamp updatedAt;
    private UUID matchRoomId;
    private UUID questionId;
    private int orderIndex;
}

