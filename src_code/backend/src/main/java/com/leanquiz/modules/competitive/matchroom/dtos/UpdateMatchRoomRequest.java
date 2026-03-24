package com.leanquiz.modules.competitive.matchroom.dtos;

import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateMatchRoomRequest {

    private UUID matchModeId;

    private Timestamp startTime;

    private String roomStatus;

    private String roomId;

    @Min(value = 1, message = "ROOM_LEVEL_INVALID")
    private int roomLevel;

    @Min(value = 2, message = "ROOM_CAPACITY_INVALID")
    private int roomCapacity;

    @Min(value = 0, message = "ROOM_ELO_INVALID")
    private int roomElo;

    @Min(value = 5, message = "NUMBER_OF_QUESTIONS_INVALID")
    private int numberOfQuestions;
}

