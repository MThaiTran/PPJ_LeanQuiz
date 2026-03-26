package com.leanquiz.modules.economy.useritem;

import java.util.UUID;

import com.leanquiz.modules.economy.item.Item;
import com.leanquiz.modules.mock.user.User;
import jakarta.persistence.*;

import com.leanquiz.common.base.entity.BaseEntity;

import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "user_item")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@SuperBuilder
public class UserItem extends BaseEntity {

    // This column is waited to be joined with User table
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "item_id")
    private Item item;

    @Column(name = "quantity")
    @Builder.Default
    private Integer quantity = 1;

    @Column(name = "is_equipped")
    @Builder.Default
    private boolean isEquipped = false;
}
