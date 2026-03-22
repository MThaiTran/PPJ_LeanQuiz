package com.leanquiz.modules.economy.chestitem;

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
@Table(name = "chest_item")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ChestItem extends BaseEntity {

    @Column(name = "chest_id")
    private UUID chestId;

    @Column(name = "item_id")
    private UUID itemId;

    @Column(name = "drop_rate", nullable = false)
    private Double dropRate;

    @Column(name = "min_drop_quantity")
    @Builder.Default
    private Integer minDropQuantity = 0;

    @Column(name = "max_drop_quantity")
    @Builder.Default
    private Integer maxDropQuantity = 1;

    @Column(name = "is_deleted")
    @Builder.Default
    private boolean isDeleted = false;
}
