package com.leanquiz.modules.economy.chest;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ChestRepository extends JpaRepository<Chest, UUID> {

    // Nested Fetch Join to get Chest with its ChestItems and their associated Items in one query w/o have to wait for
    // the item to be loaded lazily when we access it in the service layer
    @Query("SELECT c FROM Chest c " + "LEFT JOIN FETCH c.chestItems ci "
            + "LEFT JOIN FETCH ci.item "
            + "WHERE c.id = :chestId")
    Optional<Chest> getAllChestItemsByChestId(@Param("chestId") UUID chestId);

    @Query("SELECT c FROM Chest c " + "LEFT JOIN FETCH c.chestItems ci " + "LEFT JOIN FETCH ci.item")
    @Override
    Page<Chest> findAll(Pageable pageable);

    @Query("SELECT c FROM Chest c " + "LEFT JOIN FETCH c.chestItems ci "
            + "LEFT JOIN FETCH ci.item "
            + "WHERE c.id = :id")
    Optional<Chest> findByIdFetch(@Param("id") UUID id);
}
