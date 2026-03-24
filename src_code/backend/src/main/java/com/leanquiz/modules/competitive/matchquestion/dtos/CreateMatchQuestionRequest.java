package com.leanquiz.modules.competitive.matchquestion.dtos;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateMatchQuestionRequest {
    @NotNull(message = "MATCH_QUESTION_MATCH_ROOM_ID_REQUIRED")
    private UUID matchRoomId;

    @NotNull(message = "MATCH_QUESTION_QUESTION_ID_REQUIRED")
    private UUID questionId;

    private Integer orderIndex;
}

