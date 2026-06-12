package com.leanquiz.modules.lms.course.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CourseSummaryResponse {
	private UUID id;
	private String name;
	private int orderIndex;
}
