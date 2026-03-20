package com.leanquiz.modules.economy.useritem;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserItemRepository extends JpaRepository<UserItem, UUID> {

    UserItem findByUserIdAndItemId(UUID userId, UUID itemId);

    List<UserItem> findByUserId(UUID userId);
}
