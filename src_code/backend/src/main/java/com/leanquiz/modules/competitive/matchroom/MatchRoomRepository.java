package com.leanquiz.modules.competitive.matchroom;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MatchRoomRepository extends JpaRepository<MatchRoom, UUID> {}

