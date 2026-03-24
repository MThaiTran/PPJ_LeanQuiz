package com.leanquiz.modules.competitive.matchmode.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateMatchModeRequest {

    @NotBlank(message = "MATCH_MODE_NAME_REQUIRED")
    @Size(max = 100, message = "MATCH_MODE_NAME_INVALID")
    private String name;

    private String description;
}

