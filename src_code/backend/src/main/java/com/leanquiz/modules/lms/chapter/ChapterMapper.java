package com.leanquiz.modules.lms.chapter;

import com.leanquiz.modules.lms.chapter.dtos.ChapterResponse;
import com.leanquiz.modules.lms.chapter.dtos.ChapterSummaryResponse;
import com.leanquiz.modules.lms.chapter.dtos.CreateChapterRequest;
import com.leanquiz.modules.lms.chapter.dtos.UpdateChapterRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.MappingConstants;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface ChapterMapper {

    @Mapping(target = "course", ignore = true)
    Chapter toEntity(CreateChapterRequest request);

    ChapterResponse toResponseDto(Chapter entity);

    ChapterSummaryResponse toSummaryResponseDto(Chapter entity);

    @Mapping(target = "course", ignore = true)
    void updateEntityFromDto(UpdateChapterRequest request, @MappingTarget Chapter entity);
}
