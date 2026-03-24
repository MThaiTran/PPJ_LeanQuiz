package com.leanquiz.modules.competitive.h2hstat;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface H2HStatRepository extends JpaRepository<H2HStat, UUID> {}

