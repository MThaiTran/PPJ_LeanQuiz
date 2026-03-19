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

    @Column(name = "chest_id", nullable = true)
    private UUID chestId;

    @Column(name = "item_id", nullable = true)
    private UUID itemId;

    @Column(name = "drop_rate", nullable = false)
    private Double dropRate;

    @Column(name = "min_drop_quantity", nullable = true)
    private Integer minDropQuantity;

    @Column(name = "max_drop_quantity", nullable = true)
    private Integer maxDropQuantity;

    @Column(name = "is_deleted")
    private boolean isDeleted;
}
