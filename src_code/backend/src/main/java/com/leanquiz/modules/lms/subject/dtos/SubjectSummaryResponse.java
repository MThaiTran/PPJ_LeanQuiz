package com.leanquiz.modules.lms.subject.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SubjectSummaryResponse {
    private UUID id;
    private String name;
    private String description;
    private String imageUrl;
}
