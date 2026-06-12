package com.leanquiz.modules.lms.chapter;

import com.leanquiz.modules.lms.chapter.dtos.CreateChapterRequest;
import com.leanquiz.modules.lms.chapter.dtos.UpdateChapterRequest;
import com.leanquiz.modules.lms.chapter.dtos.ChapterResponse;
import com.leanquiz.modules.lms.chapter.dtos.ChapterSummaryResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface ChapterService {

    ChapterSummaryResponse createChapter(CreateChapterRequest request);

    Page<ChapterSummaryResponse> getAll(Pageable pageable);

    ChapterResponse getOne(UUID id);

    ChapterSummaryResponse updateChapter(UUID id, UpdateChapterRequest request);

    void deleteChapter(UUID id);
}
