package com.leanquiz.modules.competitive.matchquestion.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateMatchQuestionRequest {
    private UUID matchRoomId;

    private UUID questionId;

    private Integer orderIndex;
}

