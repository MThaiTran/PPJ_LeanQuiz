package com.leanquiz.modules.lms.lesson.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class LessonSummaryResponse {
    private UUID id;
    private String name;
    private String orderIndex;
}
