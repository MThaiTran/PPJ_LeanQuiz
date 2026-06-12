package com.leanquiz.modules.lms.chapter.impl;

import com.leanquiz.common.exception.AppException;
import com.leanquiz.common.exception.ErrorCode;
import com.leanquiz.modules.lms.chapter.Chapter;
import com.leanquiz.modules.lms.chapter.ChapterMapper;
import com.leanquiz.modules.lms.chapter.ChapterRepository;
import com.leanquiz.modules.lms.chapter.ChapterService;
import com.leanquiz.modules.lms.chapter.dtos.CreateChapterRequest;
import com.leanquiz.modules.lms.chapter.dtos.UpdateChapterRequest;
import com.leanquiz.modules.lms.chapter.dtos.ChapterResponse;
import com.leanquiz.modules.lms.chapter.dtos.ChapterSummaryResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ChapterServiceImpl implements ChapterService {

    private final ChapterRepository repository;
    private final ChapterMapper mapper;

    @Override
    @Transactional
    public ChapterSummaryResponse createChapter(CreateChapterRequest request) {
        Chapter entity = mapper.toEntity(request);
        Chapter saved = repository.save(entity);
        return mapper.toSummaryResponseDto(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ChapterSummaryResponse> getAll(Pageable pageable) {
        return repository.findAll(pageable).map(mapper::toSummaryResponseDto);
    }

    @Override
    @Transactional(readOnly = true)
    public ChapterResponse getOne(UUID id) {
        Chapter entity = repository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.LMS_CHAPTER_NOT_FOUND));
        return mapper.toResponseDto(entity);
    }

    @Override
    @Transactional
    public ChapterSummaryResponse updateChapter(UUID id, UpdateChapterRequest request) {
        Chapter entity = repository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.LMS_CHAPTER_NOT_FOUND));

        mapper.updateEntityFromDto(request, entity);
        Chapter updated = repository.save(entity);

        return mapper.toSummaryResponseDto(updated);
    }

    @Override
    @Transactional
    public void deleteChapter(UUID id) {
        if (!repository.existsById(id)) {
            throw new AppException(ErrorCode.LMS_CHAPTER_NOT_FOUND);
        }
        repository.deleteById(id);
    }
}
