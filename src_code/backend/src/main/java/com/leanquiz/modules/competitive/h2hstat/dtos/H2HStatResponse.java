package com.leanquiz.modules.competitive.h2hstat.dtos;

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
public class H2HStatResponse {
    private UUID id;
    private Timestamp createdAt;
    private Timestamp updatedAt;
    private String user1Id;
    private String user2Id;
    private int h2hScroreUser1;
    private int h2hScroreUser2;
}

