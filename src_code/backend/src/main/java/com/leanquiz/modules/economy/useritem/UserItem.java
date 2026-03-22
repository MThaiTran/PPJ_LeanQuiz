package com.leanquiz.modules.economy.useritem;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import com.leanquiz.common.base.entity.BaseEntity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "user_item")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserItem extends BaseEntity {

    @Column(name = "user_id")
    private UUID userId;

    @Column(name = "item_id")
    private UUID itemId;

    @Column(name = "quantity")
    @Builder.Default
    private Integer quantity = 1;

    @Column(name = "is_equipped")
    @Builder.Default
    private boolean isEquipped = false;
}
