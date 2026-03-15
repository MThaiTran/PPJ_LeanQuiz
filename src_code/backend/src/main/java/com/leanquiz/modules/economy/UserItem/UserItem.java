package com.leanquiz.modules.economy.UserItem;

import com.leanquiz.common.base.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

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
    private Integer quantity;

    @Column(name = "is_equipped")
    private boolean isEquipped;
}
