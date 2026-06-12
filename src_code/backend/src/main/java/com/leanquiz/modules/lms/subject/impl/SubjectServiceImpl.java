package com.leanquiz.modules.lms.subject.impl;

import com.leanquiz.common.exception.AppException;
import com.leanquiz.common.exception.ErrorCode;
import com.leanquiz.modules.lms.subject.Subject;
import com.leanquiz.modules.lms.subject.SubjectMapper;
import com.leanquiz.modules.lms.subject.SubjectRepository;
import com.leanquiz.modules.lms.subject.SubjectService;
import com.leanquiz.modules.lms.subject.dtos.CreateSubjectRequest;
import com.leanquiz.modules.lms.subject.dtos.UpdateSubjectRequest;
import com.leanquiz.modules.lms.subject.dtos.SubjectResponse;
import com.leanquiz.modules.lms.subject.dtos.SubjectSummaryResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SubjectServiceImpl implements SubjectService {

    private final SubjectRepository repository;
    private final SubjectMapper mapper;

    @Override
    @Transactional
    public SubjectSummaryResponse createSubject(CreateSubjectRequest request) {
        Subject entity = mapper.toEntity(request);
        Subject saved = repository.save(entity);
        return mapper.toSummaryResponseDto(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<SubjectSummaryResponse> getAll(Pageable pageable) {
        return repository.findAll(pageable).map(mapper::toSummaryResponseDto);
    }

    @Override
    @Transactional(readOnly = true)
    public SubjectResponse getOne(UUID id) {
        Subject entity = repository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.LMS_SUBJECT_NOT_FOUND));
        return mapper.toResponseDto(entity);
    }

    @Override
    @Transactional
    public SubjectSummaryResponse updateSubject(UUID id, UpdateSubjectRequest request) {
        Subject entity = repository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.LMS_SUBJECT_NOT_FOUND));

        mapper.updateEntityFromDto(request, entity);
        Subject updated = repository.save(entity);

        return mapper.toSummaryResponseDto(updated);
    }

    @Override
    @Transactional
    public void deleteSubject(UUID id) {
        if (!repository.existsById(id)) {
            throw new AppException(ErrorCode.LMS_SUBJECT_NOT_FOUND);
        }
        repository.deleteById(id);
    }
}
