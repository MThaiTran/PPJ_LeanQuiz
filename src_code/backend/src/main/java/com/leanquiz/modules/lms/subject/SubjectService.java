package com.leanquiz.modules.lms.subject;

import com.leanquiz.modules.lms.subject.dtos.CreateSubjectRequest;
import com.leanquiz.modules.lms.subject.dtos.UpdateSubjectRequest;
import com.leanquiz.modules.lms.subject.dtos.SubjectResponse;
import com.leanquiz.modules.lms.subject.dtos.SubjectSummaryResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface SubjectService {

    SubjectSummaryResponse createSubject(CreateSubjectRequest request);

    Page<SubjectSummaryResponse> getAll(Pageable pageable);

    SubjectResponse getOne(UUID id);

    SubjectSummaryResponse updateSubject(UUID id, UpdateSubjectRequest request);

    void deleteSubject(UUID id);
}
