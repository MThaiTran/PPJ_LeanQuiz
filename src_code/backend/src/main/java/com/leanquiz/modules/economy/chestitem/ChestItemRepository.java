package com.leanquiz.modules.economy.chestitem;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChestItemRepository extends JpaRepository<ChestItem, UUID> {

    List<ChestItem> findByChestId(UUID chestId);
}
