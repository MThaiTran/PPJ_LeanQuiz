package com.leanquiz.modules.economy.ChestItem;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChestItemRepository extends JpaRepository<ChestItem, UUID> {}

