package com.leanquiz.modules.economy.chestitem;

import jakarta.persistence.*;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.leanquiz.common.base.entity.BaseEntity;
import com.leanquiz.modules.economy.chest.Chest;
import com.leanquiz.modules.economy.item.Item;

import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "chest_item")
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Getter
@Setter
public class ChestItem extends BaseEntity {

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "chest_id")
    private Chest chest;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "item_id")
    private Item item;

    @Column(name = "drop_rate", nullable = false)
    private Double dropRate;

    @Column(name = "min_drop_quantity")
    @Builder.Default
    private Integer minDropQuantity = 1;

    @Column(name = "max_drop_quantity")
    @Builder.Default
    private Integer maxDropQuantity = 1;

    @Column(name = "is_deleted")
    @Builder.Default
    private boolean isDeleted = false;
}
