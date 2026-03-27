package com.leanquiz.modules.mock.user;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {

    @Query("SELECT u FROM User u " + "LEFT JOIN FETCH u.userItems ui "
            + "LEFT JOIN FETCH ui.item "
            + "WHERE u.id = :userId")
    Optional<User> findUserItemsByUserId(@Param("userId") UUID userId);
}
