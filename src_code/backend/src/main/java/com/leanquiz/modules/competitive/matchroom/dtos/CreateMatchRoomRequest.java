package com.leanquiz.modules.competitive.matchroom.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Time;
import java.sql.Timestamp;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateMatchRoomRequest {

    private UUID matchModeId;

    private Timestamp startTime;

    private String roomId;
}

