package com.leanquiz.modules.economy.chest;

import com.leanquiz.modules.economy.chestitem.ChestItem;
import jakarta.persistence.*;

import com.leanquiz.common.base.entity.AuditableEntity;
import com.leanquiz.common.constants.StatusConstant;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.List;

@Entity
@Table(name = "chest")
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Getter
@Setter
public class Chest extends AuditableEntity {

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "description")
    private String description;

    @Column(name = "price", nullable = false)
    private int price;

    @Column(name = "total_drop_quantity", nullable = false)
    @Builder.Default
    private int totalDropQuantity = 1;

    @Column(name = "status")
    @Builder.Default
    private String status = StatusConstant.STATUS_ACTIVE;

    @Column(name = "is_deleted")
    @Builder.Default
    private boolean isDeleted = false;

    @OneToMany(mappedBy = "chest", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<ChestItem> chestItems;

}
