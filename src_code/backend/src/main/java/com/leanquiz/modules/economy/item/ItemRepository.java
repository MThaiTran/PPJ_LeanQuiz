package com.leanquiz.modules.economy.item;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ItemRepository extends JpaRepository<Item, UUID> {

    List<Item> findByItemTypeId(UUID itemTypeId);

    @Query("SELECT i FROM Item i " + "LEFT JOIN FETCH i.itemType")
    List<Item> findAllWithDetail();

    @Query("SELECT i FROM Item i " + "LEFT JOIN FETCH i.itemType " + "WHERE i.id = :id")
    Optional<Item> findByIdWithDetail(@Param("id") UUID id);
}
