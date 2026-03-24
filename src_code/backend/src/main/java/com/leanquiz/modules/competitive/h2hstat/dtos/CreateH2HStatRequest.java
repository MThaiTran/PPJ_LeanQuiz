package com.leanquiz.modules.competitive.h2hstat.dtos;

import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateH2HStatRequest {

    private String user1Id;

    private String user2Id;

    @Min(value = 0, message = "H2H_STAT_SCORE_USER1_INVALID")
    private Integer h2hScroreUser1;

    @Min(value = 0, message = "H2H_STAT_SCORE_USER2_INVALID")
    private Integer h2hScroreUser2;
}

