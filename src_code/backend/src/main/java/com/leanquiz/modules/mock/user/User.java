package com.leanquiz.modules.mock.user;

import java.util.List;
import java.util.UUID;

import jakarta.persistence.*;

import com.leanquiz.common.base.entity.AuditableEntity;
import com.leanquiz.modules.economy.useritem.UserItem;

import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "\"user\"") // "user" is a reserved word in Postgres, good call on the quotes
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class User extends AuditableEntity {

    @Column(name = "username", length = 50, nullable = false)
    private String username;

    @Column(name = "email", length = 100, nullable = false, unique = true)
    private String email;

    @Column(name = "password_hash", length = 255, nullable = false)
    private String passwordHash;

    @Column(name = "role_id")
    private UUID roleId;

    @Column(name = "avatar_url")
    private String avatarUrl;

    @Builder.Default
    @Column(name = "gem_balance")
    private Integer gemBalance = 0;

    @Builder.Default
    @Column(name = "streak_count")
    private Integer streakCount = 0;

    @Builder.Default
    @Column(name = "is_deleted")
    private boolean isDeleted = false;

    @Builder.Default
    @Column(name = "status", length = 20)
    private String status = "ACTIVE";

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<UserItem> userItems;
}
