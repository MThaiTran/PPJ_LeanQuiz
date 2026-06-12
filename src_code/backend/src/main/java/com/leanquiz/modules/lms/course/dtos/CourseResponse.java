package com.leanquiz.modules.lms.course.dtos;

import com.leanquiz.modules.lms.subject.dtos.SubjectSummaryResponse;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CourseResponse {
    private UUID id;
    private String name;
    private String description;
    private int entryScore;
    private int exitScore;
    private int orderIndex;
    private SubjectSummaryResponse subject;
}
