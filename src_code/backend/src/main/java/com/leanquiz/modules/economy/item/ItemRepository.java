package com.leanquiz.modules.economy.item;

import java.util.List;
import java.util.UUID;

import com.leanquiz.modules.economy.item.dtos.ItemResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ItemRepository extends JpaRepository<Item, UUID> {

    List<Item> findByItemTypeId(UUID itemTypeId);
}
