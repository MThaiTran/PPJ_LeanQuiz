package com.leanquiz.modules.economy.item;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ItemRepository extends JpaRepository<Item, UUID>, JpaSpecificationExecutor<Item> {

    List<Item> findByItemTypeId(UUID itemTypeId);

    @Query("SELECT i FROM Item i " + "LEFT JOIN FETCH i.itemType " + "WHERE i.id = :id")
    Optional<Item> findByIdFetch(@Param("id") UUID id);

    @Query("SELECT i FROM Item i " + "LEFT JOIN FETCH i.itemType")
    @Override
    Page<Item> findAll(Pageable pageable);

    Integer countByIdIn(List<UUID> itemIds);

    @Query(
            value = "SELECT i FROM Item i LEFT JOIN FETCH i.itemType WHERE "
                    + "(:search IS NULL OR LOWER(i.name) LIKE LOWER(CONCAT('%', :search, '%'))) AND "
                    + "(:itemTypeId IS NULL OR i.itemType.id = :itemTypeId)",
            countQuery = "SELECT COUNT(i) FROM Item i WHERE "
                    + "(:search IS NULL OR LOWER(i.name) LIKE LOWER(CONCAT('%', :search, '%'))) AND "
                    + "(:itemTypeId IS NULL OR i.itemType.id = :itemTypeId)")
    Page<Item> tmpSearchItems(@Param("search") String search, @Param("itemTypeId") UUID itemTypeId, Pageable pageable);
}
