package com.leanquiz.modules.competitive.matchparticipant.dtos;

import jakarta.validation.constraints.Min;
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
public class CreateMatchParticipantRequest {

    @NotNull(message = "MATCH_PARTICIPANT_MATCH_ROOM_ID_REQUIRED")
    private UUID matchRoomId;

    @NotNull(message = "MATCH_PARTICIPANT_USER_ID_REQUIRED")
    private UUID userId;

    @Min(value = 0, message = "MATCH_PARTICIPANT_SCORE_INVALID")
    private Integer score;

    private Integer rankPosition;

    @Min(value = 0, message = "MATCH_PARTICIPANT_ELO_CHANGE_INVALID")
    private Integer eloChange;
}

