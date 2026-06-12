package com.leanquiz.modules.lms.lesson.dtos;

import com.leanquiz.modules.lms.chapter.dtos.ChapterSummaryResponse;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class LessonResponse {
    private UUID id;
    private String name;
    private String description;
    private String orderIndex;
    private float passThresholdPercentage;
    private int gemReward;
    private ChapterSummaryResponse chapter;
}
