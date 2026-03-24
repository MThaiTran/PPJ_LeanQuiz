package com.leanquiz.modules.competitive.matchmode;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MatchModeRepository extends JpaRepository<MatchMode, UUID> {}

