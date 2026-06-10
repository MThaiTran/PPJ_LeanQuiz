package com.leanquiz.modules.economy.chestitem;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ChestItemRepository extends JpaRepository<ChestItem, UUID> {

    @Query("SELECT ci FROM ChestItem ci " + "LEFT JOIN FETCH ci.item " + "WHERE ci.id = :chestItemId")
    Optional<ChestItem> findChestItemWithDetail(@Param("chestItemId") UUID chestItemId);

    boolean existsByChestIdAndItemId(UUID chestId, UUID itemId);

    Optional<ChestItem> findByChestIdAndItemId(UUID chestId, UUID itemId);

    List<ChestItem> findByChestId(UUID chestId);
}
