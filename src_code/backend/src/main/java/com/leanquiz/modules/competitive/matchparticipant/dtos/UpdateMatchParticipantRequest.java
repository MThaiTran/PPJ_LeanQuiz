package com.leanquiz.modules.competitive.matchparticipant.dtos;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateMatchParticipantRequest {

    @Min(value = 0, message = "MATCH_PARTICIPANT_SCORE_INVALID")
    private Integer score;

    private Integer rankPosition;

    @Min(value = 0, message = "MATCH_PARTICIPANT_ELO_CHANGE_INVALID")
    private Integer eloChange;
}

