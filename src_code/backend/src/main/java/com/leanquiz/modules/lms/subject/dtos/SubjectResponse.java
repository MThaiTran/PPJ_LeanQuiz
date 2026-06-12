package com.leanquiz.modules.lms.subject.dtos;

import com.leanquiz.modules.lms.course.Course;
import com.leanquiz.modules.lms.course.dtos.CourseSummaryResponse;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SubjectResponse {
    private UUID id;
    private String name;
    private String description;
    private String imageUrl;
    private List<CourseSummaryResponse> courses;
}
