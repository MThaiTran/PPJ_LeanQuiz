package com.leanquiz.modules.competitive.matchquestion;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MatchQuestionRepository extends JpaRepository<MatchQuestion, UUID> {}

