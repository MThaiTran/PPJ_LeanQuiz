package com.leanquiz.modules.lms.chapter.dtos;

import com.leanquiz.modules.lms.course.dtos.CourseSummaryResponse;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ChapterResponse {
    private UUID id;
    private String name;
    private String description;
    private String orderIndex;
    private CourseSummaryResponse course;
}
